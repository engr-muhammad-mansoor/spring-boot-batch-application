package com.accenture.exportmetadatabatch.entities;


import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name = "lcdvs")
@Data
public class Lcdvs {
    @Id
    private Long id;
    private int code;
    private Long familleId; // New field
    private Long lcdvsCode; // New field
    private String description; // New field

    public Lcdvs(Long familleCode, Long lcdvsCode, String description, Long newId) {
        this.id = newId; // Assigning the id field
        this.familleId = familleCode; // Assigning the familleCode field
        this.lcdvsCode = lcdvsCode; // Assigning the lcdvsCode field
        this.description = description; // Assigning the description field
    }


        public Lcdvs() {
            // Empty constructor needed by JPA
        }}