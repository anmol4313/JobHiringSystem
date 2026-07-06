package com.company.jobhiring.controller;

import com.company.jobhiring.model.Company;
import com.company.jobhiring.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> addCompany(@RequestBody Company company) {
        Company savedCompany = companyService.addCompany(company);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Company added successfully");
        response.put("data", savedCompany);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies() {
        return ResponseEntity.ok(companyService.getAllCompanies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable String id) {
        Company company = companyService.getCompanyById(id);
        if (company == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(company);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateCompany(@PathVariable String id, @RequestBody Company company) {
        Company updatedCompany = companyService.updateCompany(id, company);
        Map<String, Object> response = new HashMap<>();
        if (updatedCompany == null) {
            response.put("message", "Company not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response.put("message", "Company updated successfully");
        response.put("data", updatedCompany);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteCompany(@PathVariable String id) {
        boolean deleted = companyService.deleteCompany(id);
        Map<String, Object> response = new HashMap<>();
        if (!deleted) {
            response.put("message", "Company not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response.put("message", "Company deleted successfully");
        return ResponseEntity.ok(response);
    }
}
