package com.accenture.techpubs.model;

import lombok.Data;

@Data
public class FileTransferParam {

    private String remoteHost;

    private String username;

    /**
     * Set the password without encrypting
     */
    private String password;

    private String localDir;

    private String remoteDir;
    /**
     * Indicate a path of ppk file. (es. testDir/private_key.ppk)
     */
    private String privateKeyPath;
}
