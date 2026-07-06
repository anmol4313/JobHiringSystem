package com.company.jobhiring.service;

import com.company.jobhiring.model.Job;
import com.company.jobhiring.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public Job addJob(Job job) {
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(String id) {
        return jobRepository.findById(id).orElse(null);
    }

    public List<Job> getJobsByCompany(String companyId) {
        return jobRepository.findByCompanyId(companyId);
    }

    public Job updateJob(String id, Job updatedJob) {
        Job existingJob = jobRepository.findById(id).orElse(null);
        if (existingJob == null) {
            return null;
        }
        existingJob.setTitle(updatedJob.getTitle());
        existingJob.setDescription(updatedJob.getDescription());
        existingJob.setSalary(updatedJob.getSalary());
        existingJob.setExperienceRequired(updatedJob.getExperienceRequired());
        existingJob.setLocation(updatedJob.getLocation());
        existingJob.setJobType(updatedJob.getJobType());
        existingJob.setStatus(updatedJob.getStatus());
        existingJob.setCompanyId(updatedJob.getCompanyId());
        return jobRepository.save(existingJob);
    }

    public boolean deleteJob(String id) {
        if (!jobRepository.existsById(id)) {
            return false;
        }
        jobRepository.deleteById(id);
        return true;
    }
}
