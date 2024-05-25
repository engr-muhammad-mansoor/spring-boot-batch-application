package com.accenture.techpubs.msx;

import lombok.*;
import lombok.experimental.SuperBuilder;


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
