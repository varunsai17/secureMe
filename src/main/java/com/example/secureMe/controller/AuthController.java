package com.example.secureMe.controller;


import com.example.secureMe.dtos.LoginDto;
import com.example.secureMe.dtos.UserDto;
import com.example.secureMe.filters.JwtService;
import com.example.secureMe.models.User;
import com.example.secureMe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/public")
public class AuthController {

    @Autowired
    UserService userService;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JwtService jwtService;

    @GetMapping("/register")
    public User register(@RequestBody  UserDto user){

        User user1 = User.builder()
                .email(user.email())
                .password(passwordEncoder.encode(user.password()))
                .role(user.role())
                .build();

       return  userService.registerUser(user1);
    }



    @GetMapping("/login")
    public String login(@RequestBody LoginDto login){

        String email = login.email();
        String password = login.password();

        User user = userService.getUserByEmail(email);
        if(passwordEncoder.matches(password, user.getPassword())){
            return jwtService.generateToken(new org.springframework.security.core.userdetails.User(email,password, Set.of()));
        }

        return "Login Failed";
    }
}
