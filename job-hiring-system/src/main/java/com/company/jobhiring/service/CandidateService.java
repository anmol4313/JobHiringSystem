package com.company.jobhiring.service;

import com.company.jobhiring.model.Candidate;
import com.company.jobhiring.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    public Candidate addCandidate(Candidate candidate) {
        return candidateRepository.save(candidate);
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public Candidate getCandidateById(String id) {
        return candidateRepository.findById(id).orElse(null);
    }

    public Candidate updateCandidate(String id, Candidate updatedCandidate) {
        Candidate existingCandidate = candidateRepository.findById(id).orElse(null);
        if (existingCandidate == null) {
            return null;
        }
        existingCandidate.setFirstName(updatedCandidate.getFirstName());
        existingCandidate.setLastName(updatedCandidate.getLastName());
        existingCandidate.setEmail(updatedCandidate.getEmail());
        existingCandidate.setPhone(updatedCandidate.getPhone());
        existingCandidate.setSkills(updatedCandidate.getSkills());
        existingCandidate.setEducation(updatedCandidate.getEducation());
        existingCandidate.setExperience(updatedCandidate.getExperience());
        existingCandidate.setResumeUrl(updatedCandidate.getResumeUrl());
        return candidateRepository.save(existingCandidate);
    }

    public boolean deleteCandidate(String id) {
        if (!candidateRepository.existsById(id)) {
            return false;
        }
        candidateRepository.deleteById(id);
        return true;
    }
}
