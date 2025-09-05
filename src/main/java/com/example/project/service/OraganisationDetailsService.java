package com.example.project.service;

import com.example.project.beans.OrganisationDetails;

public interface OraganisationDetailsService {
    String addOrganisationDetails(OrganisationDetails organisationDetails);
    boolean updateActiveStatus(Long orgDetailsId, boolean isActive);
    boolean softDelete(Long id);
}
