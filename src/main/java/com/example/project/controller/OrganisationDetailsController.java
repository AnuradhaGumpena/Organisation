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
    public ResponseEntity<String> softDeleteOrgDetails(@RequestBody Long id) {
        boolean deleted = organisationDetailsService.softDelete(id);
        if (deleted) {
            return ResponseEntity.ok("OrganisationDetails soft deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("OrganisationDetails not found");
        }
    }
}
