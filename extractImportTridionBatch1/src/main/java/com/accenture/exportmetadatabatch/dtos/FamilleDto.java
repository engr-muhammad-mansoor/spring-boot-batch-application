package com.accenture.exportmetadatabatch.dtos;

public class FamilleDto {
    private String familleCode;
    private String description;
    private String lcdvsCode;
    private int level;

    // Getters and setters

    public String getFamilleCode() {
        return familleCode;
    }

    public void setFamilleCode(String familleCode) {
        this.familleCode = familleCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLcdvsCode() {
        return lcdvsCode;
    }

    public void setLcdvsCode(String lcdvsCode) {
        this.lcdvsCode = lcdvsCode;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
}
