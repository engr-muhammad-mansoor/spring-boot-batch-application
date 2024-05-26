package com.accenture.exportmetadatabatch;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.accenture.exportmetadatabatch.repositories")
@EntityScan(basePackages = "com.accenture.exportmetadatabatch.entities")
public class ExportMetadataBatchApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExportMetadataBatchApplication.class, args);
    }
}
