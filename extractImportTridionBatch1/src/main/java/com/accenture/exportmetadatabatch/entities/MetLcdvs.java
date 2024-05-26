package com.accenture.exportmetadatabatch.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "met_lcdvs")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MetLcdvs {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lcdvs_id_seq")
    @SequenceGenerator(name = "lcdvs_id_seq", sequenceName = "lcdvs_id_seq", allocationSize = 1)
    private Integer id;

    private Long code;

    private String phrase;

    @Column(name = "phase_marketing")
    private String phaseMarketing;

    @Column(name = "lcdvs_dataId")
    private Long lcdvsDataId;

    @Column(name = "familleId")
    private Long familleId;

    @Column(name = "date_activation")
    private String dateActivation;

    // Getters and Setters
}
