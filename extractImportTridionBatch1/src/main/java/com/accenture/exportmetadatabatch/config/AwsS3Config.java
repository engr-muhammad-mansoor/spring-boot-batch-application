package com.accenture.exportmetadatabatch.config;

import com.accenture.techpubs.aws.S3Utils;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.regions.Region;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class AwsS3Config {

    @Value("${aws.s3.region}")
    private String regionName;

    @Value("${aws.s3.access-key}")
    private String accessKey;

    @Value("${aws.s3.secret-key}")
    private String secretKey;

    @Bean
    public Region awsRegion() {
        return Region.getRegion(Regions.fromName(regionName));
    }

    @Bean
    public AWSCredentialsProvider awsCredentialsProvider() {
        return new AWSStaticCredentialsProvider(new BasicAWSCredentials(accessKey, secretKey));
    }

    @Bean
    public S3Utils s3Utils(Region region, AWSCredentialsProvider awsCredentialsProvider) {
        return new S3Utils(region, awsCredentialsProvider);
    }
}
