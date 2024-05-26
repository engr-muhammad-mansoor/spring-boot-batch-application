module com.accenture.extractimporttridionbatch {
    requires javafx.controls;
    requires javafx.fxml;
    requires spring.context;
    requires spring.batch.core;
    requires spring.orm;
    requires spring.beans;
    requires java.sql;
    requires spring.boot.autoconfigure;
    requires spring.boot;
    requires java.persistence;
    requires static lombok;
    requires spring.data.jpa;
    requires spring.data.commons;
    requires spring.batch.infrastructure;
    requires java.compiler;
    requires commons.vfs2;
    requires software.amazon.awssdk.auth;
    requires software.amazon.awssdk.services.s3;
    requires software.amazon.awssdk.regions;
    requires jsch;
    requires aws.java.sdk.s3;
    requires javax.batch.api;

    // Open the package for deep reflection by Spring and unnamed module
    opens com.accenture.exportmetadatabatch;
}
