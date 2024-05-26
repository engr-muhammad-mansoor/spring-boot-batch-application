package com.accenture.exportmetadatabatch.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "file_config")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private boolean sftpEnabled;
    private String sftpUser;
    private String sftpPassword;
    private String sftpHost;
    private int sftpPort;
    private String localFolder;
    private String s3Bucket;
}
