package com.company.jobhiring.controller;

import com.company.jobhiring.model.Application;
import com.company.jobhiring.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> applyForJob(@RequestBody Application application) {
        Application savedApplication = applicationService.applyForJob(application);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Application submitted successfully");
        response.put("data", savedApplication);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<Application>> getAllApplications() {
        return ResponseEntity.ok(applicationService.getAllApplications());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Application> getApplicationById(@PathVariable String id) {
        Application application = applicationService.getApplicationById(id);
        if (application == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(application);
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<Application>> getApplicationsByJob(@PathVariable String jobId) {
        return ResponseEntity.ok(applicationService.getApplicationsByJob(jobId));
    }

    @GetMapping("/candidate/{candidateId}")
    public ResponseEntity<List<Application>> getApplicationsByCandidate(@PathVariable String candidateId) {
        return ResponseEntity.ok(applicationService.getApplicationsByCandidate(candidateId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateApplicationStatus(@PathVariable String id, @RequestBody Application application) {
        Application updatedApplication = applicationService.updateApplicationStatus(id, application);
        Map<String, Object> response = new HashMap<>();
        if (updatedApplication == null) {
            response.put("message", "Application not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response.put("message", "Application status updated successfully");
        response.put("data", updatedApplication);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteApplication(@PathVariable String id) {
        boolean deleted = applicationService.deleteApplication(id);
        Map<String, Object> response = new HashMap<>();
        if (!deleted) {
            response.put("message", "Application not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response.put("message", "Application deleted successfully");
        return ResponseEntity.ok(response);
    }
}
