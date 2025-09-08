package com.example.project.service;

import com.example.project.beans.OrganisationDetails;
import com.example.project.dao.OrganisationDetailsDao;
import com.example.project.utils.OrganisationValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganisationDetailsServiceImpl implements OraganisationDetailsService{

    @Autowired
    private final OrganisationDetailsDao organisationDetailsDao;

    public OrganisationDetailsServiceImpl(OrganisationDetailsDao organisationDetailsDao) {
        this.organisationDetailsDao = organisationDetailsDao;
    }

    @Override
    public String addOrganisationDetails(OrganisationDetails organisationDetails) {
        List<String> errors = OrganisationValidator.validate(organisationDetails);

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", errors));
        }
            if (organisationDetails.getOrgDetailsId() == null) {
                // Insert case
                organisationDetailsDao.saveOrUpdate(organisationDetails);
                return "OrganisationDetails details inserted successfully";
            } else {
                // Update case
                organisationDetailsDao.saveOrUpdate(organisationDetails);
                return "OrganisationDetails details updated successfully";
            }

    }

    @Override
    public boolean updateActiveStatus(Long orgDetailsId, boolean isActive) {
        return organisationDetailsDao.updateActiveStatus(orgDetailsId, isActive);
    }

    @Override
    public boolean softDelete(Long id) {
        return organisationDetailsDao.softDelete(id);
    }

    @Override
    public List<OrganisationDetails> fetchByFilter(String filter) {
        return organisationDetailsDao.fetchByFilter(filter);
    }

    @Override
    public OrganisationDetails getOrganisationDetailsById(Long orgDetailsId) {
        return organisationDetailsDao.fetchById(orgDetailsId);
    }
}
