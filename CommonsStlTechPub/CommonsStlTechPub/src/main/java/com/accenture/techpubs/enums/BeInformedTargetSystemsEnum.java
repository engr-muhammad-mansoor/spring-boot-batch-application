package com.accenture.techpubs.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.Optional;

@Getter
public enum BeInformedTargetSystemsEnum {

    SL_15(1, "SL 1.5"),
    LAKEHOUSE(2, "lakehouse"),
    PAMIR(3, "pamir"),
    SL_2X(4, "SL 2.X"),
    ELERN_WEB(5, "eLearn web"),
    SEDRE_WEB(6, "Sedre web"),
    IVI(7, "IVI"),
    MY_BRAND_APP(8, "myBrand app"),
    E_LUM(9, "eLum"),
    TECH_DOC(10, "techDoc"),
    PAE_BRIC_DOC(11, "PAE/BricDoc"),
    MOPAR(12, "mopar");

    private final int id;
    private final String description;

    BeInformedTargetSystemsEnum(int id, String description){
        this.id = id;
        this.description = description;
    }

    public static int getSystemIdByDesc(String desc){
        Optional<BeInformedTargetSystemsEnum> result = Arrays.stream(BeInformedTargetSystemsEnum.values()).filter(x -> x.getDescription().equals(desc)).findFirst();
        return result.map(BeInformedTargetSystemsEnum::getId).orElse(0);
    }
}
