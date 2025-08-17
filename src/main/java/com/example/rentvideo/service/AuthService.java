package com.example.rentvideo.service;

import com.example.rentvideo.security.JwtUtil;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserDetailsService uds;

    public AuthService(AuthenticationManager authManager, JwtUtil jwtUtil, UserDetailsService uds) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.uds = uds;
    }

    public String login(String email, String password) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        var ud = uds.loadUserByUsername(email);
        return jwtUtil.generateToken(ud.getUsername());
    }
}
