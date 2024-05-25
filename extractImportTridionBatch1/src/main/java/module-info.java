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


    opens com.accenture.exportmetadatabatch to javafx.fxml;
    exports com.accenture.exportmetadatabatch;
}