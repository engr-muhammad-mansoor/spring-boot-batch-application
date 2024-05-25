package com.accenture.techpubs.azure;

import com.azure.core.util.Context;
import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobContainerClientBuilder;
import lombok.extern.log4j.Log4j2;


import java.io.File;

@Log4j2
public class AzureStorageUtils {

    private BlobContainerClient client;
    public AzureStorageUtils(String connectionString, String containerName) {
        this.client = new BlobContainerClientBuilder().connectionString(connectionString).containerName(containerName).buildClient();
        // this.client.createIfNotExists();
    }

    //fare metodo void in cui dentro creo delle cose (chiamata getBlobs)
    public void getAllBlobs(String blobName) {
        this.client.getBlobClient(blobName).exists();
    }
    public void uploadAzureFile(File fileToUpload, String blobName) throws Exception {
        log.info("Start the azure uploading of file!");
        BlobClient blobClient = this.client.getBlobClient(blobName);
        blobClient.uploadFromFile(fileToUpload.getAbsolutePath(), true);
        log.info("The file was been uploaded successfully!!");
    }
}
