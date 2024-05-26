package com.accenture.techpubs.utils;

import com.sun.istack.NotNull;
import lombok.extern.log4j.Log4j2;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.openpgp.PGPException;
import org.bouncycastle.openpgp.PGPPublicKey;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.Security;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

@Log4j2
public class ZipAndEncryptUtil {

    public static void zipFoldersAndTheirFiles(String sourceFolder, String zipName) throws IOException {
        try (ZipOutputStream zOut = new ZipOutputStream(new FileOutputStream(zipName))) {
            File sourceFolderFile = new File(sourceFolder);
            zipFiles(sourceFolderFile, sourceFolderFile, zOut);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    private static void zipFiles(File rootFolder, File currentFolder, ZipOutputStream zOut) throws IOException {
        File[] files = currentFolder.listFiles();

        if (Objects.nonNull(files)) {
            for (File file : files) {
                if (file.isDirectory()) {
                    zipFiles(rootFolder, file, zOut);
                } else {
                    String relativePath = rootFolder.toURI().relativize(file.toURI()).getPath();
                    ZipEntry zipEntry = new ZipEntry(relativePath);
                    zOut.putNextEntry(zipEntry);

                    try (FileInputStream fis = new FileInputStream(file)) {
                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = fis.read(buffer)) > 0) {
                            zOut.write(buffer, 0, length);
                        }
                    }
                    zOut.closeEntry();
                }
            }
        }
    }

    public static void executeMultipleFilesToZip(File[] srcFiles, String folderName, String zipFolderPathToCreate) throws IOException {

        log.info("Start zip Creation ...");
        String[] directories = folderName.split("/");
        Files.createDirectories(Paths.get(zipFolderPathToCreate));
        FileOutputStream fos = new FileOutputStream(zipFolderPathToCreate + "/" + directories[directories.length - 1] + ".zip");
        ZipOutputStream zipOut = new ZipOutputStream(fos);

        Arrays.stream(srcFiles).forEach(fileToZip -> {
            try {
                FileInputStream fis = new FileInputStream(fileToZip);
                ZipEntry zipEntry = new ZipEntry(fileToZip.getName());
                zipOut.putNextEntry(zipEntry);
                byte[] bytes = new byte[1024];
                int length;
                while ((length = fis.read(bytes)) >= 0) {
                    zipOut.write(bytes, 0, length);
                }
                fis.close();
            } catch (IOException e) {
                log.error("OPS! There are problems with files!", e);
            }
        });

        zipOut.close();
        fos.close();
        log.info("End zip Creation ...");
    }

    public static void executeMultipleFilesToZip(@NotNull List<File> srcFiles, String folderName, String zipFolderPathToCreate) throws IOException {
        File[] filesArray = new File[srcFiles.size()];
        executeMultipleFilesToZip(srcFiles.toArray(filesArray), folderName, zipFolderPathToCreate);
    }

    public static void deleteZippedFiles(File[] files) {
        for (File file : files) {
            log.info("Si sta cancellando il file {}", file.getName());
            if (file.delete()) {
                log.info("Il file è stato cancellato.");
            }
        }
    }

    public static void deleteZippedFiles(List<File> files) {
        File[] filesArray = new File[files.size()];
        deleteZippedFiles(files.toArray(filesArray));
    }

    /**
     * This method encrypt an existing zip file and return the filename of zip
     *
     * @param extPublicKeyPath
     * @param folderName
     * @param zippedFilesPath
     * @return
     * @throws IOException
     * @throws PGPException
     */
    public static String gpgEncryptZips(String privateKeyPath, String extPublicKeyPath, String folderName, String zippedFilesPath) throws Exception {
        PGPPublicKey extPubKey = GPGEncryptService.readPublicKey(extPublicKeyPath);

        String[] splittedFolder = folderName.split("/");
        String zipName = "/" + splittedFolder[splittedFolder.length - 1] + ".zip";
        String fileName = zippedFilesPath + zipName;

        Security.addProvider(new BouncyCastleProvider());
        log.info("Encrypt with GPG method.");
        File inputFile = new File(fileName);
        File outputFile = new File(fileName + ".gpg");
        GPGEncryptService.encryptAndSignFile(inputFile, outputFile, extPubKey, privateKeyPath, "techpubs2024", true, true);
        log.info("End of GPG Encryption, zip was been encrypted");

        if (inputFile.delete()) {
            log.info(fileName + " was deleted successfully!");
        } else {
            log.info("It is impossible to delete " + fileName + ". It is actually opened.");
        }
        return fileName;
    }

    /**
     * This method encrypt an existing zip file and return the filename of zip
     *
     * @param extPublicKeyPath
     * @param zipName
     * @param zippedFilesPath
     * @return
     * @throws IOException
     * @throws PGPException
     */
    public static String gpgEncryptZipsWithZipName(String privateKeyPath, String extPublicKeyPath, String zipName, String zippedFilesPath, String inputFileName) throws Exception {
        PGPPublicKey extPubKey = GPGEncryptService.readPublicKey(extPublicKeyPath);

        if (Files.notExists(Paths.get(zippedFilesPath))) Files.createDirectories(Paths.get(zippedFilesPath));

        String fileName = zippedFilesPath.concat("/").concat(zipName);

        Security.addProvider(new BouncyCastleProvider());
        log.info("Encrypt with GPG method.");
        File inputFile = new File(inputFileName);
        File outputFile = new File(fileName + ".gpg");
        if (outputFile.createNewFile()) {
            log.info("GPG File was created... write on it");
        }
        GPGEncryptService.encryptAndSignFile(inputFile, outputFile, extPubKey, privateKeyPath, "techpubs2024", true, true);
        log.info("End of GPG Encryption, zip was been encrypted");

        if (inputFile.delete()) {
            log.info(fileName + " was deleted successfully!");
        } else {
            log.info("It is impossible to delete " + fileName + ". It is actually opened.");
        }
        return fileName;
    }

    public static void extractZip(String zipFilePath, String extractFolder) {
        byte[] buffer = new byte[1024];

        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFilePath))) {
            ZipEntry zipEntry = zis.getNextEntry();

            while (zipEntry != null) {
                String fileName = zipEntry.getName();
                File newFile = new File(extractFolder + File.separator + fileName);

                // Crea tutte le directory necessarie
                new File(newFile.getParent()).mkdirs();

                try (FileOutputStream fos = new FileOutputStream(newFile)) {
                    int len;
                    while ((len = zis.read(buffer)) > 0) {
                        fos.write(buffer, 0, len);
                    }
                }

                zipEntry = zis.getNextEntry();
            }
            zis.closeEntry();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void unzipAllFromDirectory(String zipFilePath, String destDirectory) throws IOException {
        File destDir = new File(destDirectory);
        if (!destDir.exists()) {
            destDir.mkdirs();
        }

        File zipFileDirectory = new File(zipFilePath);
        if (zipFileDirectory.isDirectory()) {
            File[] zipsToUnzip = zipFileDirectory.listFiles();
            if (Objects.nonNull(zipsToUnzip)) {
                for (File zip : zipsToUnzip) {
                    byte[] buffer = new byte[1024];
                    try (ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(zip))) {
                        ZipEntry zipEntry = zipInputStream.getNextEntry();

                        while (Objects.nonNull(zipEntry)) {
                            String fileName = zipEntry.getName();
                            File newFile = new File(destDirectory + File.separator + fileName);

                            // Se l'entry è una directory, creala
                            if (zipEntry.isDirectory()) {
                                newFile.mkdirs();
                            } else {
                                // Se l'entry è un file, estrailo
                                new File(newFile.getParent()).mkdirs();
                                try (FileOutputStream fos = new FileOutputStream(newFile)) {

                                    int len;
                                    while ((len = zipInputStream.read(buffer)) > 0) {
                                        fos.write(buffer, 0, len);
                                    }

                                }
                            }
                            zipEntry = zipInputStream.getNextEntry();

                        }
                    }
                }

            }

        }

    }
}
