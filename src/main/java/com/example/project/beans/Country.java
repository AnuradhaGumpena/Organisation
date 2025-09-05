package com.example.project.beans;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema
public class Country {
    @Schema(description = "Unique identifier of the country", example = "1")
    private Long countryId;
    @Schema(description = "Name of the country", example = "India")
    private String countryNm;
}
