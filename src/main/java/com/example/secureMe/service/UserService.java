package com.example.secureMe.service;

import com.example.secureMe.Repository.UserRepository;
import com.example.secureMe.dtos.JobExperienceDto;
import com.example.secureMe.models.JobExperience;
import com.example.secureMe.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;


     public User getUserByEmail(String email){

        User user =  userRepository.getUserByEmail(email);
        return user;

    };

    public User registerUser(User user) {
        return userRepository.save(user);
    }


    public List<JobExperience> getJobsByEmail(String email){
        return userRepository.getJobByEmail(email);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
