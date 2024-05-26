package com.accenture.exportmetadatabatch.entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "met_famille_thesaurus")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MetFamilleThesaurus {

    @Id
    private Long id;

    @Column(name = "famille_id")
    private Long familleId;

    @Column(name = "language_id")
    private Long languageId;

    private String description;

    // Getters and Setters
}
