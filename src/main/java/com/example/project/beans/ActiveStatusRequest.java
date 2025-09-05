package com.example.project.beans;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description="bean for active status")
public class ActiveStatusRequest {
    @Schema(description = "Unique identifier of the organisation details record", example = "101")
    private Long orgDetailsId;
    @Schema(description = "Flag to indicate if the organisation is active", example = "true")
    private boolean isActive;
}
