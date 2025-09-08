package com.example.project.controller;

import com.example.project.beans.ActiveStatusRequest;
import com.example.project.beans.OrganisationDetails;
import com.example.project.service.OraganisationDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orgDetails")
public class OrganisationDetailsController {
    @Autowired
    private OraganisationDetailsService organisationDetailsService;

    @PostMapping("/saveOrganisationDetails")
    public String saveOrganisationDetails(@RequestBody OrganisationDetails organisationDetails) {
        return  organisationDetailsService.addOrganisationDetails(organisationDetails);

    }

    @PostMapping("/updateActiveStatus")
    public ResponseEntity<String> updateActiveStatus(@RequestBody ActiveStatusRequest request) {
        boolean updated = organisationDetailsService.updateActiveStatus(
                request.getOrgDetailsId(), request.isActive()
        );
        if (updated) {
            return ResponseEntity.ok("Active status updated successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("OrganisationDetails not found with ID " + request.getOrgDetailsId());
        }
    }

    @PostMapping("/softDeleteOrgDetails")
    public ResponseEntity<String> softDeleteOrganisation(@RequestBody Map<String, Long> request) {
        Long orgDetailsId = request.get("orgDetailsId");

        boolean deleted = organisationDetailsService.softDelete(orgDetailsId);
        if (deleted) {
            return ResponseEntity.ok("OrganisationDetails soft deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("OrganisationDetails not found");
        }
    }

    @PostMapping("/filter")
    public ResponseEntity<List<OrganisationDetails>> fetchOrganisations(
            @RequestBody Map<String, String> request) {

        String filter = request.get("filter"); // "all", "active", "inactive"
        List<OrganisationDetails> result = organisationDetailsService.fetchByFilter(filter);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/fetchById")
    public ResponseEntity<OrganisationDetails> fetchById(@RequestBody Map<String, Long> request) {
        Long orgDetailsId = request.get("orgDetailsId");
        OrganisationDetails details = organisationDetailsService.getOrganisationDetailsById(orgDetailsId);
        return ResponseEntity.ok(details);
    }

}
