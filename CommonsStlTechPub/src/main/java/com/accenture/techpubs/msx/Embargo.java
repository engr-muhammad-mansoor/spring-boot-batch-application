package com.accenture.techpubs.msx;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Embargo {
    private String year;
    private String brand;
    private String model;
    private String market;
    private String date;

}
