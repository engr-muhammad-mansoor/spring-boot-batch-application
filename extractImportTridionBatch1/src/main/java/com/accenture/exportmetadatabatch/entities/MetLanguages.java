package com.accenture.exportmetadatabatch.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "met_languages")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MetLanguages {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "languages_id_seq")
    @SequenceGenerator(name = "languages_id_seq", sequenceName = "languages_id_seq", allocationSize = 1)
    private Integer id;

    private String code;

    private String description;

    private String langue;

    // Getters and Setters
}
