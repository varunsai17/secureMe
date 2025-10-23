package com.example.secureMe.controller;

import com.example.secureMe.dtos.JobExperienceDto;
import com.example.secureMe.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class JobController {

    @Autowired
    JobService jobService;

    @PostMapping("/addJob/{email}")
    public void addJobsByEmail(@PathVariable String email, @RequestBody List<JobExperienceDto> jobExperienceDto){
        jobService.addJobsByEmail(email,jobExperienceDto);
    }
}
