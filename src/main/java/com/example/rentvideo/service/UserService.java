package com.example.rentvideo.service;

import com.example.rentvideo.dto.RegisterRequest;
import com.example.rentvideo.model.User;

public interface UserService {
    User register(RegisterRequest r);
    User getByEmailOrThrow(String email);
}
