package com.accenture.techpubs.msx;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Publication {
    private String id;
    private String itemType;
    private String title;
    private String fileType;
    private String url;

}
