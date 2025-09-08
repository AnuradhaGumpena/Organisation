package com.example.project.dao;

import com.example.project.beans.OrganisationDetails;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Repository

public class OrganisationDetailsDaoImpl implements OrganisationDetailsDao{
    private final NamedParameterJdbcTemplate jdbcTemplate;

    @Value("${queries.insertOrgDetails}")
    private String insertOrgDetails;

    @Value("${queries.updateOrgDetails}")
    private String updateOrgDetails;

    @Value("${queries.updateOrgActive}")
    private String updateActiveQuery;

    @Value("${queries.softDeleteOrgDetails}")
    private String softDeleteQuery;

    @Value("${queries.fetch.all}")
    private String fetchAll;

    @Value("${queries.fetch.active}")
    private String fetchActive;

    @Value("${queries.fetch.inactive}")
    private String fetchInactive;

    @Value("${queries.fetch.byId}")
    private String fetchById;

    public OrganisationDetailsDaoImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void saveOrUpdate(OrganisationDetails orgDetails) {
        String query = orgDetails.getOrgDetailsId() == null ? insertOrgDetails : updateOrgDetails;
        // Generate custom UUID if not already set
        if (orgDetails.getAssociateOrgId() == null) {
            String prefix = orgDetails.getName().substring(0, 3).toUpperCase(); // no fallback
//            String randomPart = UUID.randomUUID().toString();
            String randomPart = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
             String randomNum=prefix + randomPart;
//            System.out.println("random Number:"+randomNum);
            orgDetails.setAssociateOrgId(randomNum);
        }
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("orgDetailsId", orgDetails.getOrgDetailsId()) // only used in update
                .addValue("orgId", orgDetails.getOrgId())
                .addValue("orgTypeId", orgDetails.getOrgTypeId())
                .addValue("name", orgDetails.getName())
                .addValue("phoneNo1", orgDetails.getPhoneNo1())
                .addValue("phoneNo2", orgDetails.getPhoneNo2())
                .addValue("orgEmail", orgDetails.getOrgEmail())
                .addValue("website", orgDetails.getWebsite())
                .addValue("firstNm", orgDetails.getFirstNm())
                .addValue("lastNm", orgDetails.getLastNm())
                .addValue("phoneNo", orgDetails.getPhoneNo())
                .addValue("email", orgDetails.getEmail())
                .addValue("address", orgDetails.getAddress())
                .addValue("locality", orgDetails.getLocality())
                .addValue("city", orgDetails.getCity())
                .addValue("district", orgDetails.getDistrict())
                .addValue("state", orgDetails.getState())
                .addValue("pincode", orgDetails.getPincode())
                .addValue("countryId", orgDetails.getCountryId())
                .addValue("gstNo", orgDetails.getGstNo())
                .addValue("licenseNo", orgDetails.getLicenseNo())
                .addValue("narcoSH", orgDetails.getNarcoSh())
                .addValue("tanNo", orgDetails.getTanNo())
                .addValue("termsConditions", orgDetails.getTermsConditions())
                .addValue("associateOrgId", orgDetails.getAssociateOrgId()) // always set
                        .addValue("createdTime", LocalDateTime.now());
        jdbcTemplate.update(query, params);

    }

    @Override
    public boolean updateActiveStatus(Long orgDetailsId, boolean isActive) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("orgDetailsId", orgDetailsId)
                .addValue("isEnable", isActive);
        return jdbcTemplate.update(updateActiveQuery, params) > 0;
    }

    @Override
    public int softDelete(Long id) {


        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id)
                .addValue("deletedTime", LocalDateTime.now());

        return jdbcTemplate.update(softDeleteQuery, params); // returns affected row count
    }

    @Override
    public List<OrganisationDetails> fetchByFilter(String filter) {
        String queryKey;
        switch (filter.toLowerCase()) {
            case "active":
                queryKey = fetchActive;
                break;
            case "inactive":
                queryKey = fetchInactive;
                break;
            default:
                queryKey = fetchAll;
        }
        return jdbcTemplate.query(queryKey, new BeanPropertyRowMapper<>(OrganisationDetails.class));
    }

    @Override
    public OrganisationDetails fetchById(Long orgDetailsId) {

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("orgDetailsId", orgDetailsId);

        return jdbcTemplate.queryForObject(
                fetchById, params, new BeanPropertyRowMapper<>(OrganisationDetails.class)
        );
    }

}