package com.technova.eshop.controller;

import com.technova.eshop.dto.*;
import com.technova.eshop.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller xử lý Đăng ký, Đăng nhập và Lấy thông tin tài khoản hiện tại.
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "1. Authentication API", description = "Xác thực tài khoản, Đăng ký và Đăng nhập nhận JWT")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Đăng ký tài khoản khách hàng mới")
    public ResponseEntity<ApiResponse<UserDTO>> register(@Valid @RequestBody RegisterRequest request) {
        UserDTO user = authService.register(request);
        return new ResponseEntity<>(
                ApiResponse.created(user, "Đăng ký tài khoản thành công! Vui lòng đăng nhập."),
                HttpStatus.CREATED
        );
    }

    @PostMapping("/login")
    @Operation(summary = "Đăng nhập hệ thống & Nhận Bearer JWT Token")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse authResponse = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success(authResponse, "Đăng nhập thành công!"));
    }

    @GetMapping("/me")
    @Operation(summary = "Lấy thông tin hồ sơ của người dùng đang đăng nhập")
    public ResponseEntity<ApiResponse<UserDTO>> getCurrentUser() {
        UserDTO user = authService.getCurrentUserProfile();
        return ResponseEntity.ok(ApiResponse.success(user, "Lấy thông tin tài khoản thành công!"));
    }
}
