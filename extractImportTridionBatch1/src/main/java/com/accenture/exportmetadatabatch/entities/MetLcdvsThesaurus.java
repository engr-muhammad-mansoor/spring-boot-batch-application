package com.accenture.exportmetadatabatch.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "met_lcdvs_thesaurus")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MetLcdvsThesaurus {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lcdvs_thesaurus_id_seq")
    @SequenceGenerator(name = "lcdvs_thesaurus_id_seq", sequenceName = "lcdvs_thesaurus_id_seq", allocationSize = 1)
    private Integer id;

    @Column(name = "languages_id")
    private Long languagesId;

    @Column(name = "lcdvs_id")
    private Long lcdvsId;

    private String description;

    // Getters and Setters
}
