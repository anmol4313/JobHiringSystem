package com.company.jobhiring.controller;

import com.company.jobhiring.model.Candidate;
import com.company.jobhiring.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> addCandidate(@RequestBody Candidate candidate) {
        Candidate savedCandidate = candidateService.addCandidate(candidate);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Candidate added successfully");
        response.put("data", savedCandidate);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        return ResponseEntity.ok(candidateService.getAllCandidates());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable String id) {
        Candidate candidate = candidateService.getCandidateById(id);
        if (candidate == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(candidate);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateCandidate(@PathVariable String id, @RequestBody Candidate candidate) {
        Candidate updatedCandidate = candidateService.updateCandidate(id, candidate);
        Map<String, Object> response = new HashMap<>();
        if (updatedCandidate == null) {
            response.put("message", "Candidate not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response.put("message", "Candidate updated successfully");
        response.put("data", updatedCandidate);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteCandidate(@PathVariable String id) {
        boolean deleted = candidateService.deleteCandidate(id);
        Map<String, Object> response = new HashMap<>();
        if (!deleted) {
            response.put("message", "Candidate not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response.put("message", "Candidate deleted successfully");
        return ResponseEntity.ok(response);
    }
}
