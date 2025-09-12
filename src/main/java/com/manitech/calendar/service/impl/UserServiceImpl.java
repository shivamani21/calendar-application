package com.manitech.calendar.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.manitech.calendar.dto.LoginDto;
import com.manitech.calendar.dto.UserDto;
import com.manitech.calendar.entity.User;
import com.manitech.calendar.repository.UserRepository;
import com.manitech.calendar.security.JwtUtil;
import com.manitech.calendar.service.UserService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager,
                           JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }


    @Override
    public List<User> getAllUsers() { return userRepository.findAll(); }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                 .orElseThrow(() -> new EntityNotFoundException("User not found id: " + id));
    }

    @Override
    public User registerUser(UserDto userDto) {
        if(userRepository.existsByEmail(userDto.getEmail())){
            throw new IllegalArgumentException("Email already exists");
        }
        User u = new User();
        u.setEmail(userDto.getEmail());
        u.setName(userDto.getName());
        u.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return userRepository.save(u);
    }

    @Override
    public String loginUser(LoginDto loginDto) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Invalid credentials");
        }

        // generate token
        return jwtUtil.generateToken(loginDto.getEmail());
    }

    @Override
    public User findByEmail(String email) {
        Optional<User> opt = userRepository.findByEmail(email);
        return opt.orElseThrow(() -> new EntityNotFoundException("User not found: " + email));
    }
    
    @Override
    public void deleteById(Long id) {
    	User user = userRepository.findById(id)
    			.orElseThrow(() -> new RuntimeException("User Not Found"));
    	
    	 userRepository.delete(user);
    }
}
