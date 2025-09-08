package com.example.project.service;

import com.example.project.beans.OrganisationDetails;

import java.util.List;

public interface OraganisationDetailsService {
    String addOrganisationDetails(OrganisationDetails organisationDetails);
    boolean updateActiveStatus(Long orgDetailsId, boolean isActive);
    boolean softDelete(Long id);
    List<OrganisationDetails> fetchByFilter(String filter);
    OrganisationDetails getOrganisationDetailsById(Long orgDetailsId);
}
