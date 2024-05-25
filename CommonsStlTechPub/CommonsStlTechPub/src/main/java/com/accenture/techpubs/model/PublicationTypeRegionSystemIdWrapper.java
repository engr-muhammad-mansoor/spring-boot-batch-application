package com.accenture.techpubs.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
public class PublicationTypeRegionSystemIdWrapper implements Serializable {
    private static final long serialVersionUID = 4139441644261912886L;

    private List<PublicationTypeRegionSystemId> objects;
}
