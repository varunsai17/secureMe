package com.example.secureMe.service;

import com.example.secureMe.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;


@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    @Autowired
    UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        try{
            User user  = userService.getUserByEmail(username);

            String password = user.getPassword();

            Set<SimpleGrantedAuthority> authorities =Set.of(
                    new SimpleGrantedAuthority( "ROLE_"+user.getRole().toString())
            );

            return new org.springframework.security.core.userdetails.User(username,password,authorities);
        }
        catch(NoSuchElementException exception){
            throw new UsernameNotFoundException("Email is not present");
        }



    }
}
