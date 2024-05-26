package com.accenture.exportmetadatabatch.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "met_famille")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MetFamille {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String phrase;

    @Column(name = "date_lancement")
    private Date dateLancement;

    @Column(name = "familles_data_id")
    private Long famillesDataId;

    private String code;

    // Getters and Setters
}
