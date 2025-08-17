package com.example.rentvideo.service;

import com.example.rentvideo.dto.RegisterRequest;
import com.example.rentvideo.model.Role;
import com.example.rentvideo.model.User;
import com.example.rentvideo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    @Override
    @Transactional
    public User register(RegisterRequest r) {
        if (repo.existsByEmail(r.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        Role role = r.getRole() == null ? Role.CUSTOMER : r.getRole();

        User u = User.builder()
                .email(r.getEmail())
                .passwordHash(encoder.encode(r.getPassword()))
                .firstName(r.getFirstName())
                .lastName(r.getLastName())
                .role(role)
                .build();

        return repo.save(u);
    }

    @Override
    public User getByEmailOrThrow(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}
