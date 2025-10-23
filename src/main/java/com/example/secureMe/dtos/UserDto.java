package com.example.secureMe.dtos;

import com.example.secureMe.enums.Role;

public record UserDto(String email, String password, Role role) {

}
