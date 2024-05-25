package com.accenture.exportmetadatabatch.entities;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "linguals")
@Data
public class Lingual {
    @Id
    private Long id;
    private String code;

    // getters and setters
}