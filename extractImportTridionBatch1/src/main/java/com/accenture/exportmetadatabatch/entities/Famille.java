package com.accenture.exportmetadatabatch.entities;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "famille")
@Data
public class Famille {
    public Famille(Long id, String code, String description) {
        this.id = id;
        this.code = code;
        this.description = description;
    }

    public Famille(Long id, String code, String description, int level) {
        this.id = id;
        this.code = code;
        this.description = description;
        this.level = level;
    }

    public Famille(String code, String description, int level) {
        this.code = code;
        this.description = description;
        this.level = level;
    }

    public Famille() {

    }

    @Id
    private Long id;
    private String code;
    private String description;
    private int level;

    // getters and setters
}