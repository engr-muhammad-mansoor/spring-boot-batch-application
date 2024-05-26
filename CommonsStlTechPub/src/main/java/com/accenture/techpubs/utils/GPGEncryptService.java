package com.accenture.techpubs.utils;

;
import com.amazonaws.util.IOUtils;
import lombok.extern.log4j.Log4j2;
import org.bouncycastle.bcpg.ArmoredOutputStream;
import org.bouncycastle.openpgp.*;
import org.bouncycastle.openpgp.operator.bc.BcKeyFingerprintCalculator;
import org.bouncycastle.openpgp.operator.jcajce.*;

import java.io.*;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.Security;
import java.util.Iterator;

import static com.amazonaws.util.IOUtils.*;

@Log4j2
public class GPGEncryptService {


    /**
     * @param inputFile                 - The file to encrypt
     * @param outputFile                - The encrypted output file
     * @param externalPublicKey         - The public key for the encryption
     * @param signingPrivateKeyPath     - The private key to apply for the signature
     * @param signingPrivateKeyPassword - The passphrase associated to the privateKey
     * @param isArmor                   - a flag that indicate if apply ArmoredOutputStream
     * @param withIntegrityCheck        - a Flag that indicate if check the integrity
     * @throws IOException
     * @throws PGPException
     */
    public static void encryptAndSignFile(File inputFile, File outputFile, PGPPublicKey externalPublicKey, String signingPrivateKeyPath, String signingPrivateKeyPassword, boolean isArmor, boolean withIntegrityCheck) throws PGPException, IOException {
        PGPEncryptedDataGenerator pgpEncryptedDataGenerator = new PGPEncryptedDataGenerator(new JcePGPDataEncryptorBuilder(PGPEncryptedData.CAST5).setWithIntegrityPacket(withIntegrityCheck).setSecureRandom(new SecureRandom()).setProvider("BC"));

        pgpEncryptedDataGenerator.addMethod(new JcePublicKeyKeyEncryptionMethodGenerator(externalPublicKey).setProvider("BC"));

        OutputStream fileOutStream = new FileOutputStream(outputFile);
        if (isArmor) {
            fileOutStream = new ArmoredOutputStream(fileOutStream);
        }

        OutputStream encryptedOutStream = pgpEncryptedDataGenerator.open(fileOutStream, new byte[1 << 16]);
        PGPCompressedDataGenerator comData = new PGPCompressedDataGenerator(PGPCompressedData.ZIP);
        OutputStream compressedOutStream = comData.open(encryptedOutStream);

        try {
            InputStream keyInputStream = new FileInputStream(signingPrivateKeyPath);
            PGPSecretKey secretKey = readSecretKey(keyInputStream);
            PGPPrivateKey privateKey = secretKey.extractPrivateKey(new JcePBESecretKeyDecryptorBuilder().setProvider("BC").build(signingPrivateKeyPassword.toCharArray()));

            PGPSignatureGenerator signatureGenerator = new PGPSignatureGenerator(new JcaPGPContentSignerBuilder(secretKey.getPublicKey().getAlgorithm(), PGPUtil.SHA1).setProvider("BC"));
            signatureGenerator.init(PGPSignature.BINARY_DOCUMENT, privateKey);

            Iterator it = secretKey.getPublicKey().getUserIDs();
            if (it.hasNext()) {
                PGPSignatureSubpacketGenerator ssg = new PGPSignatureSubpacketGenerator();
                ssg.addSignerUserID(false, (String) it.next());
                signatureGenerator.setHashedSubpackets(ssg.generate());
            }
            signatureGenerator.generateOnePassVersion(false).encode(compressedOutStream);

            PGPLiteralDataGenerator lg = new PGPLiteralDataGenerator();
            OutputStream literalDataOutStream = lg.open(compressedOutStream, PGPLiteralDataGenerator.BINARY, inputFile);

            FileInputStream fileInputStreamFile = new FileInputStream(inputFile);
            byte[] bytes = toByteArray(fileInputStreamFile);

            literalDataOutStream.write(bytes);
            signatureGenerator.update(bytes);
            signatureGenerator.generate().encode(compressedOutStream);

            literalDataOutStream.close();
            lg.close();
            compressedOutStream.close();
            comData.close();
            pgpEncryptedDataGenerator.close();
            fileOutStream.close();
            fileInputStreamFile.close();
        } catch (PGPException e) {
            log.error("Error during sing and encrypt file: ", e);
            throw new PGPException("Error during sing and encrypt method.");
        }

    }

    public static PGPPublicKey readPublicKey(String publicKeyFilePath) throws IOException, PGPException, NoSuchAlgorithmException, NoSuchProviderException {
        Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());

        try (InputStream publicKeyInputStream = new FileInputStream(publicKeyFilePath)) {
            return readPublicKey(publicKeyInputStream);
        }
    }

    public static PGPPublicKey readPublicKey(InputStream publicKeyInputStream) throws IOException, PGPException, NoSuchAlgorithmException, NoSuchProviderException {
        PGPObjectFactory pgpObjectFactory = new PGPObjectFactory(PGPUtil.getDecoderStream(publicKeyInputStream), new BcKeyFingerprintCalculator());
        Object nextObject = pgpObjectFactory.nextObject();
        if (nextObject instanceof PGPPublicKeyRing) {
            PGPPublicKeyRing publicKeyRing = (PGPPublicKeyRing) nextObject;
            Iterator<PGPPublicKey> keyIterator = publicKeyRing.getPublicKeys();
            return keyIterator.next();
        }

        return null;
    }

    public static PGPSecretKey readSecretKey(InputStream var0) throws IOException, PGPException {
        PGPSecretKeyRingCollection var1 = new PGPSecretKeyRingCollection(PGPUtil.getDecoderStream(var0), new JcaKeyFingerprintCalculator());
        Iterator var2 = var1.getKeyRings();

        while (var2.hasNext()) {
            PGPSecretKeyRing var3 = (PGPSecretKeyRing) var2.next();
            Iterator var4 = var3.getSecretKeys();

            while (var4.hasNext()) {
                PGPSecretKey var5 = (PGPSecretKey) var4.next();
                if (var5.isSigningKey()) {
                    return var5;
                }
            }
        }

        throw new IllegalArgumentException("Can't find signing key in key ring.");
    }
}
