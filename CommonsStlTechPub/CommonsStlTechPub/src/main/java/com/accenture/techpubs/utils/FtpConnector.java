package com.accenture.techpubs.utils;

import com.accenture.techpubs.model.FileTransferParam;
import com.jcraft.jsch.ChannelSftp;
import io.mongock.utils.CollectionUtils;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.net.PrintCommandListener;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPSClient;

import java.io.*;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

@Log4j2
public class FtpConnector {

    private static FTPSClient connect(FileTransferParam fileTransferParam) throws IOException {
        FTPSClient ftpClient = new FTPSClient();
        try {
            ftpClient.connect(fileTransferParam.getRemoteHost(), 21);
            ftpClient.enterLocalPassiveMode();
            ftpClient.login(fileTransferParam.getUsername(), fileTransferParam.getPassword());
        } catch ( Exception e) {
            log.error(e.getMessage());
            throw e;
        }
        return ftpClient;
    }

    public static void download(FileTransferParam fileTransferParam) throws IOException {

        FTPSClient ftpClient = connect(fileTransferParam);

        try {

            File downloadFile = new File(fileTransferParam.getLocalDir());
            OutputStream outputStream = new BufferedOutputStream(new FileOutputStream(downloadFile));
            ftpClient.setFileType(FTP.BINARY_FILE_TYPE);
            ftpClient.retrieveFile(fileTransferParam.getRemoteDir(), outputStream);
            ftpClient.logout();
            ftpClient.disconnect();

            log.info("File downloaded successfully: {}", fileTransferParam.getLocalDir());

        } catch (Exception e) {
            log.error(e.getMessage());
            throw e;
        }
    }

    public static void downloadDirectory(FileTransferParam fileTransferParam) throws IOException {

        FTPSClient ftpClient = connect(fileTransferParam);

        try {

            FTPFile[] files = ftpClient.listFiles(fileTransferParam.getRemoteDir());
            log.info("There are {} files to download", files.length);

            if(CollectionUtils.isNotNullOrEmpty(files)){
                for (FTPFile file : files) {
                    if(!file.isFile()){
                        // if is a directory (can be only archive) continue with the next file
                        continue;
                    }
                    File baseDirectory = new File(fileTransferParam.getLocalDir());
                    if(!baseDirectory.exists()){
                        baseDirectory.mkdirs();
                    }
                    File newFile = new File(fileTransferParam.getLocalDir().concat("/").concat(file.getName()));
                    if(!newFile.exists()){
                        newFile.createNewFile();
                    }

                    ftpClient.setFileType(FTP.BINARY_FILE_TYPE);
                    FileOutputStream os = new FileOutputStream(newFile);
                    String filePathToDownload = fileTransferParam.getRemoteDir().concat("/").concat(file.getName());
                    ftpClient.retrieveFile(filePathToDownload, os);
                    os.close();
                }
            }

            ftpClient.logout();
            ftpClient.disconnect();

            log.info("File downloaded successfully: {}", fileTransferParam.getLocalDir());

        } catch (Exception e) {
            log.error(e.getMessage());
            throw e;
        }
    }

    public static void upload(FileTransferParam fileTransferParam) throws IOException {

        FTPSClient ftpClient = connect(fileTransferParam);

        try {

            File uploadFile = new File(fileTransferParam.getLocalDir());
            InputStream inputStream = new FileInputStream(uploadFile);
            ftpClient.setFileType(FTP.BINARY_FILE_TYPE);
            ftpClient.storeFile(fileTransferParam.getRemoteDir(), inputStream);
            ftpClient.logout();
            ftpClient.disconnect();

            log.info("File uploaded successfully: {}", fileTransferParam.getRemoteDir());

        } catch (Exception e) {
            log.error(e.getMessage());
            throw e;
        }
    }

    /**
     * Move a file to another Folder on FTP server
     * @param connectionInfo - contains the necessary data to connect to server
     * @param originalPath - contains the path were is present the file to move
     * @param targetPath - contains the path were the files will be moved
     * @throws IOException - throws the IO execption if necessary
     */
    public static void moveFile(FileTransferParam connectionInfo, String originalPath, String targetPath) throws IOException {
        FTPSClient ftpClient = connect(connectionInfo);
        try{
            ftpClient.rename(originalPath, targetPath);
            ftpClient.logout();
            ftpClient.disconnect();
            log.info("File moved successfully: {}", originalPath);
        } catch (Exception e){
            log.error(e.getMessage());
            throw e;
        }
    }
}
