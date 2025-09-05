package com.example.project.dao;

import com.example.project.beans.OrganisationDetails;

public interface OrganisationDetailsDao {
    void saveOrUpdate(OrganisationDetails organisationDetails);
    boolean updateActiveStatus(Long orgDetailsId, boolean isActive);
    int softDelete(Long id);
}
