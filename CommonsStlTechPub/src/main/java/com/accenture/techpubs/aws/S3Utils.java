package com.accenture.techpubs.aws;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.regions.Region;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.*;
import com.amazonaws.services.s3.transfer.TransferManager;
import com.amazonaws.services.s3.transfer.TransferManagerBuilder;
import com.amazonaws.services.s3.transfer.Upload;
import com.amazonaws.services.s3.transfer.model.UploadResult;
import lombok.extern.log4j.Log4j2;

import java.io.File;

@Log4j2
public class S3Utils {

    public static final String DIRECTORY_SEPARATOR = "/";
    private final AmazonS3 s3client;

    private final TransferManager transferManager;

    public S3Utils(Region region, AWSCredentialsProvider awsCredentialsProvider) {
        this.s3client = AmazonS3ClientBuilder.standard().withRegion(region.getName()).withCredentials(awsCredentialsProvider).build();
        this.transferManager = TransferManagerBuilder.standard().withS3Client(this.s3client).build();
    }

    public S3Object getFile(String bucketName, String filePath) {
        try {
            return s3client.getObject(new GetObjectRequest(bucketName, filePath));
        } catch (AmazonS3Exception ex) {
            log.error("Unable to get file", ex);
            throw ex;
        }
    }

    public void downloadFile(String bucketName, String filePath, File file) {
        try {
            log.info("Download from S3: from {} to {}", filePath, file.getAbsolutePath());
            s3client.getObject(new GetObjectRequest(bucketName, filePath), file);
        } catch (AmazonS3Exception ex) {
            log.error("Unable to get file", ex);
            throw ex;
        }
    }

    public void downloadMultipleFiles(String bucketName, String subFolder, String folderPath) {
        try {
            log.info("Listing objects");
            final ListObjectsV2Request req = new ListObjectsV2Request().withBucketName(bucketName).withDelimiter("delimiter").withPrefix(subFolder);
            ListObjectsV2Result result;
            do {
                result = s3client.listObjectsV2(req);
                for (S3ObjectSummary objectSummary : result.getObjectSummaries()) {
                    if (!objectSummary.getKey().endsWith(DIRECTORY_SEPARATOR)) {
                        StringBuilder sb = new StringBuilder();
                        s3client.getObject(new GetObjectRequest(bucketName, objectSummary.getKey()), new File(sb.append(folderPath).append(DIRECTORY_SEPARATOR).append(objectSummary.getKey()).toString()));

                    }
                }

                req.setContinuationToken(result.getNextContinuationToken());
            } while (result.isTruncated());
            log.info("Files downloaded from s3 bucket: {}", (result.getObjectSummaries().size() - 1));
        } catch (AmazonServiceException ase) {
            log.error("Caught an AmazonServiceException, which means your request made it to Amazon S3, but was rejected with an error response for some reason.");
            log.error("Error Message: {}", ase.getMessage());
            log.error("HTTP Status Code: {}", ase.getStatusCode());
            log.error("AWS Error Code: {}", ase.getErrorCode());
            log.error("Error Type: {}", ase.getErrorType());
            log.error("Request ID: {}", ase.getRequestId());
            throw ase;
        } catch (AmazonClientException ace) {
            log.error("Caught an AmazonClientException, which means the client encountered an internal error while trying to communicate with S3, such as not being able to access the network.");
            log.error("Error Message: {}", ace.getMessage());
            throw ace;
        }
    }

    public ObjectListing listFiles(String bucketName, String prefix) {

        ListObjectsRequest listObjects = new ListObjectsRequest();
        listObjects.setBucketName(bucketName);
        listObjects.setPrefix(prefix);

        return s3client.listObjects(listObjects);
    }

    public UploadResult uploadFile(String bucketName, String s3FilePath, File file) throws InterruptedException {

        try {

            PutObjectRequest request = new PutObjectRequest(bucketName, s3FilePath, file);

            Upload result = transferManager.upload(request);

            return result.waitForUploadResult();

        } catch (Exception e) {
            log.error("Unable to upload file", e);
            throw e;
        }

    }

    public void uploadFileAsync(String bucketName, String filePath, File file) {

        try {
            PutObjectRequest request = new PutObjectRequest(bucketName, filePath, file);

            transferManager.upload(request);
        } catch (Exception ex) {
            log.error("Unable to upload file", ex);
            throw ex;
        }
    }

    public void moveToOtherFolder(String bucketName, String s3ToProcessPath, String s3ArchivePath) {
        try {
            CopyObjectRequest req = new CopyObjectRequest();
            req.setSourceBucketName(bucketName);
            req.setSourceKey(s3ToProcessPath);
            req.setDestinationBucketName(bucketName);
            req.setDestinationKey(s3ArchivePath);

            log.info("Start copy files from {} to {}", s3ToProcessPath, s3ArchivePath);
            s3client.copyObject(req);
            log.info("Files was copied from {} to {}", s3ToProcessPath, s3ArchivePath);
            s3client.deleteObject(bucketName, s3ToProcessPath);
            log.info("Deleted original file from {}", s3ToProcessPath);
        } catch (Exception ex) {
            log.error("Error ");
            throw ex;
        }
    }

}
