package com.example.project.utils;

import com.example.project.beans.OrganisationDetails;
import static com.example.project.utils.ErrorMessages.*;
import java.util.ArrayList;
import java.util.List;

public class OrganisationValidator {

    public static List<String> validate(OrganisationDetails org) {
        List<String> errors = new ArrayList<>();

        // Mandatory
        if (org.getName() == null || org.getName().isBlank()) errors.add(ORG_NAME_REQUIRED);
        if (org.getOrgTypeId() == null) errors.add(ORG_TYPE_REQUIRED);
        if (org.getPhoneNo1() == null || org.getPhoneNo1().isBlank()) errors.add(PHONE_REQUIRED);
        if (org.getOrgEmail() == null || org.getOrgEmail().isBlank()) errors.add(EMAIL_REQUIRED);
        if (org.getAddress() == null || org.getAddress().isBlank()) errors.add(ADDRESS_REQUIRED);
        if (org.getCity() == null || org.getCity().isBlank()) errors.add(CITY_REQUIRED);
        if (org.getState() == null || org.getState().isBlank()) errors.add(STATE_REQUIRED);
        if (org.getPincode() == null || org.getPincode().isBlank()) errors.add(PINCODE_REQUIRED);
        if (org.getCountryId() == null) errors.add(COUNTRY_REQUIRED);
        if (org.getTermsConditions() == null || org.getTermsConditions().isBlank()) errors.add(TERMS_REQUIRED);

        // Format
        if (org.getOrgEmail() != null && !org.getOrgEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            errors.add(INVALID_EMAIL);
        }
        if (org.getWebsite() != null && !org.getWebsite().matches("^(https?://)?(www\\.)?[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}(/.*)?$")) {
            errors.add(INVALID_WEBSITE);
        }
        if (org.getGstNo() != null && !org.getGstNo().matches("^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[1-9A-Z]{1}Z[0-9A-Z]{1}$")) {
            errors.add(INVALID_GST);
        }
        if (org.getTanNo() != null && !org.getTanNo().matches("^[A-Z]{4}[0-9]{5}[A-Z]{1}$")) {
            errors.add(INVALID_TAN);
        }
        if (org.getPhoneNo1() != null && !org.getPhoneNo1().matches("^[0-9]{10}$")) {
            errors.add(INVALID_PHONE);
        }
        if (org.getPincode() != null && !org.getPincode().matches("^[1-9][0-9]{5}$")) {
            errors.add(INVALID_PINCODE_FORMAT);
        }

        return errors;
    }
}

