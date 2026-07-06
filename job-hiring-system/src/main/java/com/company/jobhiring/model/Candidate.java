package com.company.jobhiring.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "candidates")
public class Candidate {

    @Id
    private String id;

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private List<String> skills;
    private String education;
    private String experience;
    private String resumeUrl;
}
