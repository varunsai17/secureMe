package com.example.secureMe.controller;


import com.example.secureMe.dtos.JobExperienceDto;
import com.example.secureMe.models.JobExperience;
import com.example.secureMe.models.User;
import com.example.secureMe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/{email}")
    @PreAuthorize("#email == authentication.name or hasRole('ADMIN')")
    public List<JobExperience> getAllJobsByEmail(@PathVariable String email){


        User user = userService.getUserByEmail(email);
        List<JobExperience> jobExperienceList =  userService.getJobsByEmail(email);
        return jobExperienceList;
    }


}
