package com.example.rentvideo.service;

import com.example.rentvideo.dto.RegisterRequest;
import com.example.rentvideo.dto.UserResponse;

public interface UserService {
    UserResponse registerUser(RegisterRequest request);
}
