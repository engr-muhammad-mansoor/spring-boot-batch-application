package com.accenture.exportmetadatabatch.config;

import com.accenture.exportmetadatabatch.entities.Lcdvs;

import java.util.List;

public class ItemsLevel1 {
    private String code;
    private int level;
    private String description;
    private List<Lcdvs> lcdvsList;

    public ItemsLevel1(String code, int level, String description, List<Lcdvs> lcdvsList) {
        this.code = code;
        this.level = level;
        this.description = description;
        this.lcdvsList = lcdvsList;
    }

    // getters and setters
}
