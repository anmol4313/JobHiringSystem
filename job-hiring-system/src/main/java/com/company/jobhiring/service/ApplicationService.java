package com.company.jobhiring.service;

import com.company.jobhiring.model.Application;
import com.company.jobhiring.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Application applyForJob(Application application) {
        if (application.getApplicationDate() == null || application.getApplicationDate().isEmpty()) {
            application.setApplicationDate(LocalDateTime.now().format(DATE_FORMATTER));
        }
        if (application.getStatus() == null || application.getStatus().isEmpty()) {
            application.setStatus("APPLIED");
        }
        return applicationRepository.save(application);
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Application getApplicationById(String id) {
        return applicationRepository.findById(id).orElse(null);
    }

    public List<Application> getApplicationsByCandidate(String candidateId) {
        return applicationRepository.findByCandidateId(candidateId);
    }

    public List<Application> getApplicationsByJob(String jobId) {
        return applicationRepository.findByJobId(jobId);
    }

    public Application updateApplicationStatus(String id, Application updatedApplication) {
        Application existingApplication = applicationRepository.findById(id).orElse(null);
        if (existingApplication == null) {
            return null;
        }
        existingApplication.setStatus(updatedApplication.getStatus());
        existingApplication.setCoverLetter(updatedApplication.getCoverLetter());
        return applicationRepository.save(existingApplication);
    }

    public boolean deleteApplication(String id) {
        if (!applicationRepository.existsById(id)) {
            return false;
        }
        applicationRepository.deleteById(id);
        return true;
    }
}
