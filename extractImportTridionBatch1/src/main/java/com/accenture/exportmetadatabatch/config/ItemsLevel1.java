package com.accenture.exportmetadatabatch.config;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class ItemsLevel1 {
    private String familyCode;
    private int familyLevel;
    private String familyDescription;
    private List<LcdvsDto> lcdvsList;
    private List<Object[]> lcdvsList1;

    public ItemsLevel1(String familyCode, int familyLevel, String familyDescription, List<LcdvsDto> lcdvsList ,String a) {
        this.familyCode = familyCode;
        this.familyLevel = familyLevel;
        this.familyDescription = familyDescription;
        this.lcdvsList = lcdvsList;
    }

    public ItemsLevel1(String familyCode, int familyLevel, String familyDescription, String lcdvsCode, String lcdvsDescription, int lcdvsLevel) {
        this.familyCode = familyCode;
        this.familyLevel = familyLevel;
        this.familyDescription = familyDescription;
        this.lcdvsList = null; // Ensure that lcdvsList is initialized to null in this constructor
        // Assign lcdvsCode, lcdvsDescription, and lcdvsLevel if needed
    }

    public ItemsLevel1(String familleCode, int familleLevel, String familleDescription, List<Object[]> lcdvsList) {
        this.familyCode = familyCode;
        this.familyLevel = familyLevel;
        this.familyDescription = familyDescription;
        this.lcdvsList1 = lcdvsList; // Ensure that lcdvsList is initialized to null in this constructor
        // Assign lcdvsCode, lcdvsDescription, and lcdvsLevel if needed
    }
}
