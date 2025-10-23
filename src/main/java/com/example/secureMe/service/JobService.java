package com.example.secureMe.service;

import com.example.secureMe.Repository.JobRepository;
import com.example.secureMe.Repository.UserRepository;
import com.example.secureMe.dtos.JobExperienceDto;
import com.example.secureMe.models.JobExperience;
import com.example.secureMe.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Service
public class JobService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    JobRepository jobRepository;

    public void addJobsByEmail(String email, List<JobExperienceDto> jobExperienceDto) {

        List<JobExperience> jobExperienceList = new ArrayList<>();



        User user = userRepository.getUserByEmail(email);

        Stream.iterate(0, i->i<jobExperienceDto.size(), i->i+1)
                .forEach(i-> {
                            JobExperience jobExperience = JobExperience.builder()
                                    .startDate(jobExperienceDto.get(i).startDate())
                                    .endDate(jobExperienceDto.get(i).endDate())
                                    .jobRole(jobExperienceDto.get(i).jobRole())
                                    .companyName(jobExperienceDto.get(i).company())
                                    .user(user)
                                    .build();

                            jobExperienceList.add(jobExperience);
                        }
                );

        jobExperienceList.forEach(jobExperience -> user.getJobExperienceList().add(jobExperience));

        System.out.println(jobExperienceList);
        jobExperienceList.forEach(job->jobRepository.save(job));
    }
}
