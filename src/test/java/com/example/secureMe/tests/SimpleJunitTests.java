package com.example.secureMe.tests;


import com.example.secureMe.Repository.UserRepository;
import com.example.secureMe.enums.Role;
import com.example.secureMe.models.User;
import com.example.secureMe.service.UserService;
import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SimpleJunitTests {


    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;

    @Autowired
    PasswordEncoder passwordEncoder;



    @Test
    public void testGetUserByEmail() {


        User user = userService.getUserByEmail("a@gmail.com");

        User user1 = User.builder()
                .email("a@gmail.com")
                .password(passwordEncoder.encode("aispass"))
                .role(Role.USER)
                .build();

        // Tell Mockito: "When the userRepository is called with the test email, return our expected user."
        when(userRepository.getUserByEmail("a@gmail.com"))
                .thenReturn(user);


        // 3. Assert (Verify the result)

        assertEquals(user1,user);
    }
}
