package com.accenture.techpubs.model;

import lombok.Data;

@Data
public class SftpParam {

    private String remoteHost;

    private String username;

    private String password;

    private String localDir;

    private String remoteDir;
}
