package com.btvn.bai3.service;

import com.btvn.bai3.dto.AuthResponse;
import com.btvn.bai3.dto.LoginRequest;
import com.btvn.bai3.entity.User;

public interface AuthService {
    String register(User user);
    AuthResponse login(LoginRequest request);

}
