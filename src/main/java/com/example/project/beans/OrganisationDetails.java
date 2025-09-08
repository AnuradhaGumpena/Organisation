package com.example.project.beans;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(name="organisation_details_xref", description = "table name")
public class OrganisationDetails {
        @Schema(description = "Unique identifier of the organisation details record", example = "101")
        private Long orgDetailsId;
        @Schema(description = "Organisation unique identifier", example = "10")
        private Long orgId;
        @Schema(description = "Organisation type identifier", example = "3")
        private Long orgTypeId;
        @Schema(description = "Legal/registered name of the organisation", example = "TechCorp Pvt Ltd")
        private String name;
        @Schema(description = "Primary phone number of the organisation", example = "+91-9876543210")
        private String phoneNo1;
        @Schema(description = "Secondary phone number of the organisation", example = "+91-9123456780")
        private String phoneNo2;
        @Schema(description = "Official organisation email address", example = "info@techcorp.com")
        private String orgEmail;
        @Schema(description = "Official website of the organisation", example = "https://www.techcorp.com")
        private String website;
        @Schema(description = "First name of the contact person", example = "Anuradha")
        private String firstNm;
        @Schema(description = "Last name of the contact person", example = "Sharma")
        private String lastNm;
        @Schema(description = "Contact person's phone number", example = "+91-9876501234")
        private String phoneNo;
        @Schema(description = "Contact person's email address", example = "anuradha.sharma@techcorp.com")
        private String email;
        @Schema(description = "Address line of the organisation", example = "Plot No 45, Software Park")
        private String address;
        @Schema(description = "Locality of the organisation", example = "HITEC City")
        private String locality;
        @Schema(description = "City where the organisation is located", example = "Hyderabad")
        private String city;
        @Schema(description = "District of the organisation", example = "Ranga Reddy")
        private String district;
        @Schema(description = "State where the organisation is registered", example = "Telangana")
        private String state;
        @Schema(description = "Postal code / ZIP code", example = "500081")
        private String pincode;
        @Schema(description = "Country identifier", example = "1")
        private Long countryId;
        @Schema(description = "GST number of the organisation", example = "36ABCDE1234F1Z5")
        private String gstNo;
        @Schema(description = "License number of the organisation", example = "LIC-987654")
        private String licenseNo;
        @Schema(description = "Narcotics control license number", example = "NARCO-2025-001")
        private String narcoSh;
        @Schema(description = "Tax Deduction and Collection Account Number (TAN)", example = "HYDT12345A")
        private String tanNo;
        @Schema(description = "Terms and conditions of the organisation", example = "Payment should be made within 30 days of invoice")
        private String termsConditions;
        @Schema(description = "Flag to indicate if the organisation is active", example = "true")
        private Boolean isActive;
        @Schema(description = "Flag to indicate if the organisation is enabled in the system", example = "true")
        private Boolean isEnable;
        @Schema(description = "Random number for Organisation", example = "TEC9464fefa-ef50-4425-82e9-ea228265ec41")
        private String associateOrgId;
        @Schema(description = "Current time", example = "2025-08-19 11:42:06.981954")
        private LocalDateTime createdTime;
    }

