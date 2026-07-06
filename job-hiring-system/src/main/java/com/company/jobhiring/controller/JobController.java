package com.company.jobhiring.controller;

import com.company.jobhiring.model.Job;
import com.company.jobhiring.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> addJob(@RequestBody Job job) {
        Job savedJob = jobService.addJob(job);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Job added successfully");
        response.put("data", savedJob);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable String id) {
        Job job = jobService.getJobById(id);
        if (job == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(job);
    }

    @GetMapping("/company/{companyId}")
    public ResponseEntity<List<Job>> getJobsByCompany(@PathVariable String companyId) {
        return ResponseEntity.ok(jobService.getJobsByCompany(companyId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateJob(@PathVariable String id, @RequestBody Job job) {
        Job updatedJob = jobService.updateJob(id, job);
        Map<String, Object> response = new HashMap<>();
        if (updatedJob == null) {
            response.put("message", "Job not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response.put("message", "Job updated successfully");
        response.put("data", updatedJob);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteJob(@PathVariable String id) {
        boolean deleted = jobService.deleteJob(id);
        Map<String, Object> response = new HashMap<>();
        if (!deleted) {
            response.put("message", "Job not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response.put("message", "Job deleted successfully");
        return ResponseEntity.ok(response);
    }
}
