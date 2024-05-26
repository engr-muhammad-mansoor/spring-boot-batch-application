package com.accenture.techpubs.utils;

import com.accenture.techpubs.model.PublicationTypeRegionSystemId;
import com.accenture.techpubs.model.PublicationTypeRegionSystemIdWrapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.log4j.Log4j2;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

@Log4j2
public class STLUtility {

    public int getPublicationTypeRegionSystemId(ObjectMapper objectMapper, String region, String publicationType) throws IOException {
        List<PublicationTypeRegionSystemId> results = objectMapper.readValue(Paths.get("/src/main/resources/PubTypeAndSystemIdAndRegion.json").toFile(), PublicationTypeRegionSystemIdWrapper.class).getObjects();
        int systemId = 1;
        if (results != null && !results.isEmpty()) {
            Optional<PublicationTypeRegionSystemId> opt = results.stream().filter(x -> x.getRegion().equals(region) && x.getPublicationType().equals(publicationType)).findFirst();
            if (opt.isPresent()) {
                log.info("There is a system id for publication type {} and region {}", publicationType, region);
                systemId = opt.get().getSystemId();
            }
        }
        return systemId;
    }
}
