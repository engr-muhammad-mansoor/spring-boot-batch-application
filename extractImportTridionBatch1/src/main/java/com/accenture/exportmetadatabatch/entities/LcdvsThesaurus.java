package com.accenture.exportmetadatabatch.entities;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "lcdvs_thesaurus")
public class LcdvsThesaurus {
    @Id
    private Long id;
    private Long fkLcdvsId;
    private Long fkLingualId;
    private String description;

    // getters and setters
}