package com.example.project.dao;

import com.example.project.beans.OrganisationDetails;

import java.util.List;

public interface OrganisationDetailsDao {
    void saveOrUpdate(OrganisationDetails organisationDetails);
    boolean updateActiveStatus(Long orgDetailsId, boolean isActive);
    boolean softDelete(Long id);
    List<OrganisationDetails> fetchByFilter(String filter);
    OrganisationDetails fetchById(Long orgDetailsId);
}
