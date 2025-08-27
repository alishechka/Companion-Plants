package org.example.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CompanionPlant {
    private String commonName;
    private String scientificName;
    private String helps;
    private String helpedBy;
    private String attracts;
    private String repelsOrDisrupts;
    private String avoid;
    private String comments;
}

