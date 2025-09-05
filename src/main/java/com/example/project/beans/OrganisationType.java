package com.example.project.beans;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema
public class OrganisationType {
    @Schema(description = "Unique identifier of the organisation type", example = "101")
    private Long orgTypeId;
    @Schema(description = "Name of the organisation type", example = "Hospital")
    private String orgTypeNm;

}
