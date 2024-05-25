package com.accenture.techpubs.utils;

import com.accenture.techpubs.model.FileTransferParam;
import com.jcraft.jsch.*;
import lombok.extern.log4j.Log4j2;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.openssl.PEMKeyPair;
import org.bouncycastle.openssl.PEMParser;
import org.bouncycastle.openssl.jcajce.JcaPEMKeyConverter;

import java.io.FileReader;
import java.io.IOException;
import java.security.Security;
import java.util.Objects;

@Log4j2
public class SftpConnector {

    private static ChannelSftp connect(FileTransferParam fileTransferParam) throws JSchException {
        try {
            JSch jsch = new JSch();
            if(Objects.isNull(fileTransferParam.getPassword())) {
                jsch.addIdentity(fileTransferParam.getPrivateKeyPath());
            }
            Session session = jsch.getSession(fileTransferParam.getUsername(), fileTransferParam.getRemoteHost(), 22);
            if(Objects.nonNull(fileTransferParam.getPassword())) {
                session.setPassword(fileTransferParam.getPassword());
            }else{
                session.setConfig("StrictHostKeyChecking", "no");
            }
            session.connect();

            return (ChannelSftp) session.openChannel("sftp");

        } catch (Exception e) {
            log.error("Error during connection on SFTP Server!", e);
            throw e;
        }

    }

    public static void download(FileTransferParam fileTransferParam) throws JSchException, SftpException {

        ChannelSftp channel = connect(fileTransferParam);

        if(channel != null){
            try {

                channel.connect();
                channel.get(fileTransferParam.getRemoteDir(), fileTransferParam.getLocalDir());
                channel.exit();

                log.info("File downloaded successfully: "+ fileTransferParam.getLocalDir());

            } catch (Exception e) {
                log.error("Error during downloading objects from SFTP Server!", e);
                throw e;
            }
        }
    }

    public static void upload(FileTransferParam fileTransferParam) throws JSchException, SftpException {

        ChannelSftp channel = connect(fileTransferParam);

        if(channel != null){
            try {

                channel.connect();
                channel.put(fileTransferParam.getLocalDir(), fileTransferParam.getRemoteDir());
                channel.exit();

                log.info("File uploaded successfully: "+ fileTransferParam.getRemoteDir());

            } catch (Exception e) {
                log.error("Error during upload on sftp server!!", e);
                throw e;
            }
        }
    }
}
