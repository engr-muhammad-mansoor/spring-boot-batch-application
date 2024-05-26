package com.accenture.techpubs.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
public class PublicationTypeRegionSystemId implements Serializable {

    private static final long serialVersionUID = -7133322115649769385L;

    private Integer systemId;

    private String publicationType;

    private String region;
    private String outputFormat;

}

