package com.technova.eshop.service;

import com.technova.eshop.dto.AuthResponse;
import com.technova.eshop.dto.LoginRequest;
import com.technova.eshop.dto.RegisterRequest;
import com.technova.eshop.dto.UserDTO;

public interface AuthService {
    UserDTO register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    UserDTO getCurrentUserProfile();
}
