package com.accenture.exportmetadatabatch.entities;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "famille_thesaurus")
@Data
public class FamilleThesaurus {
    @Id
    private Long id;
    private Long fkFamilleId;
    private Long fkLingualId;
    private String description;

    // getters and setters
}