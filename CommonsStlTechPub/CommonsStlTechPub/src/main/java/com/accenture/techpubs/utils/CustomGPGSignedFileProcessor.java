package com.accenture.techpubs.utils;

import org.bouncycastle.bcpg.ArmoredOutputStream;
import org.bouncycastle.bcpg.BCPGOutputStream;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.openpgp.*;
import org.bouncycastle.openpgp.jcajce.JcaPGPObjectFactory;
import org.bouncycastle.openpgp.operator.jcajce.JcaKeyFingerprintCalculator;
import org.bouncycastle.openpgp.operator.jcajce.JcaPGPContentSignerBuilder;
import org.bouncycastle.openpgp.operator.jcajce.JcaPGPContentVerifierBuilderProvider;
import org.bouncycastle.openpgp.operator.jcajce.JcePBESecretKeyDecryptorBuilder;

import java.io.*;
import java.security.Security;
import java.util.Iterator;

public class CustomGPGSignedFileProcessor {
    public static void verifyFile(InputStream var0, InputStream var1) throws Exception {
        var0 = PGPUtil.getDecoderStream(var0);
        JcaPGPObjectFactory var2 = new JcaPGPObjectFactory(var0);
        PGPCompressedData var3 = (PGPCompressedData)var2.nextObject();
        var2 = new JcaPGPObjectFactory(var3.getDataStream());
        PGPOnePassSignatureList var4 = (PGPOnePassSignatureList)var2.nextObject();
        PGPOnePassSignature var5 = var4.get(0);
        PGPLiteralData var6 = (PGPLiteralData)var2.nextObject();
        InputStream var7 = var6.getInputStream();
        PGPPublicKeyRingCollection var9 = new PGPPublicKeyRingCollection(PGPUtil.getDecoderStream(var1), new JcaKeyFingerprintCalculator());
        PGPPublicKey var10 = var9.getPublicKey(var5.getKeyID());
        FileOutputStream var11 = new FileOutputStream(var6.getFileName());
        var5.init((new JcaPGPContentVerifierBuilderProvider()).setProvider("BC"), var10);

        int var8;
        while((var8 = var7.read()) >= 0) {
            var5.update((byte)var8);
            var11.write(var8);
        }

        var11.close();
        PGPSignatureList var12 = (PGPSignatureList)var2.nextObject();
        if (var5.verify(var12.get(0))) {
            System.out.println("signature verified.");
        } else {
            System.out.println("signature verification failed.");
        }

    }

    public static void signFile(String encryptedFilePath, InputStream secretKey, OutputStream var2, char[] passPhrase, boolean var4) throws IOException, PGPException {
        if (var4) {
            var2 = new ArmoredOutputStream((OutputStream)var2);
        }

        PGPSecretKey var5 = GPGEncryptService.readSecretKey(secretKey);
        PGPPrivateKey var6 = var5.extractPrivateKey((new JcePBESecretKeyDecryptorBuilder()).setProvider("BC").build(passPhrase));
        PGPSignatureGenerator var7 = new PGPSignatureGenerator((new JcaPGPContentSignerBuilder(var5.getPublicKey().getAlgorithm(), 2)).setProvider("BC"));
        var7.init(0, var6);
        Iterator var8 = var5.getPublicKey().getUserIDs();
        if (var8.hasNext()) {
            PGPSignatureSubpacketGenerator var9 = new PGPSignatureSubpacketGenerator();
            var9.addSignerUserID(false, (String)var8.next());
            var7.setHashedSubpackets(var9.generate());
        }

        PGPCompressedDataGenerator var16 = new PGPCompressedDataGenerator(2);
        BCPGOutputStream var10 = new BCPGOutputStream(var16.open((OutputStream)var2));
        var7.generateOnePassVersion(false).encode(var10);
        File var11 = new File(encryptedFilePath);
        PGPLiteralDataGenerator var12 = new PGPLiteralDataGenerator();
        OutputStream var13 = var12.open(var10, 'b', var11);
        FileInputStream var14 = new FileInputStream(var11);

        int var15;
        while((var15 = var14.read()) >= 0) {
            var13.write(var15);
            var7.update((byte)var15);
        }

        var12.close();
        var7.generate().encode(var10);
        var16.close();
        if (var4) {
            ((OutputStream)var2).close();
        }

    }

//    public static void main(String[] var0) throws Exception {
//        Security.addProvider(new BouncyCastleProvider());
//        FileInputStream var1;
//        if (var0[0].equals("-s")) {
//            FileOutputStream var2;
//            if (var0[1].equals("-a")) {
//                var1 = new FileInputStream(var0[3]);
//                var2 = new FileOutputStream(var0[2] + ".asc");
//                signFile(var0[2], var1, var2, var0[4].toCharArray(), true);
//            } else if(var0[1].equals("-b")){
//                var1 = new FileInputStream(var0[2]);
//                var2 = new FileOutputStream(var0[1] + ".bpg");
//                signFile(var0[1], var1, var2, var0[3].toCharArray(), false);
//            } else {
//                var1 = new FileInputStream(var0[2]);
//                var2 = new FileOutputStream(var0[1]);
//                signFile(var0[1], var1, var2, var0[3].toCharArray(), false);
//            }
//        } else if (var0[0].equals("-v")) {
//            var1 = new FileInputStream(var0[1]);
//            FileInputStream var3 = new FileInputStream(var0[2]);
//            verifyFile(var1, var3);
//        } else {
//            System.err.println("usage: SignedFileProcessor -v|-s [-a] file keyfile [passPhrase]");
//        }
//
//    }
}
