package com.company.jobhiring.repository;

import com.company.jobhiring.model.Application;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends MongoRepository<Application, String> {

    List<Application> findByCandidateId(String candidateId);

    List<Application> findByJobId(String jobId);

    List<Application> findByStatus(String status);
}
