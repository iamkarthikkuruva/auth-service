package com.karthik.auth.service;

import com.karthik.auth.entity.Role;
import com.karthik.auth.entity.User;
import com.karthik.auth.exception.UserNotFoundException;
import com.karthik.auth.payload.SigninRequest;
import com.karthik.auth.payload.SigninResponse;
import com.karthik.auth.payload.SignupRequest;
import com.karthik.auth.payload.SignupResponse;
import com.karthik.auth.repo.UserDetailsRepository;
import com.karthik.auth.util.JwtUtil;
import com.karthik.auth.util.RoleUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.HashSet;
import java.util.Set;

@Service
public class AuthService {

    @Autowired
    private UserDetailsRepository userDetailsRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RoleUtil roleUtil;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;

    public SignupResponse registerUser(SignupRequest dto) {
        if (userDetailsRepo.existsByEmail(dto.getEmail())) {
            throw new UserNotFoundException("Email Already Exist!");
        }
        if (userDetailsRepo.existsByPhone(dto.getPhone())) {
            throw new UserNotFoundException("Phone no Already Exist!");
        }
        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setPhone(dto.getPhone());
        Set<String> userRoles = dto.getRole();
        Set<Role> roles = new HashSet<>();
        roleUtil.mapRoles(userRoles, roles);
        user.setRoles(roles);
        userDetailsRepo.save(user);
        SignupResponse response = new SignupResponse();

        response.setMessage("User "+user.getEmail()+" registered successfully.");
        response.setStatus("SUCCESS");
        return response;
    }

    public SigninResponse authenticate(SigninRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtUtil.generateJwtToken(authentication);
        User user = (User) authentication.getPrincipal();
        SigninResponse response = new SigninResponse();
        response.setAccessToken(token);
        response.setUser(user);
        response.setTokenType("Bearer");
        return response;
    }
}
