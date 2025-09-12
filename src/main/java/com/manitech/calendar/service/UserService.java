package com.manitech.calendar.service;

import com.manitech.calendar.dto.LoginDto;
import com.manitech.calendar.dto.UserDto;
import com.manitech.calendar.entity.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Long id);

    // new:
    User registerUser(UserDto userDto);
    String loginUser(LoginDto loginDto);
    void deleteById(Long id);
    User findByEmail(String email);
}
