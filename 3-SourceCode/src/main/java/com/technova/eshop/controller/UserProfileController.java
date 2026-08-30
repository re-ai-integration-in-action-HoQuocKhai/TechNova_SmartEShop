package com.technova.eshop.controller;

import com.technova.eshop.dto.ApiResponse;
import com.technova.eshop.dto.UserDTO;
import com.technova.eshop.service.AuthService;
import com.technova.eshop.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller cho phép người dùng xem và cập nhật hồ sơ cá nhân của mình.
 */
@RestController
@RequestMapping("/api/v1/user/profile")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "7. User Profile API", description = "Quản lý thông tin tài khoản cá nhân")
public class UserProfileController {

    private final AuthService authService;
    private final UserService userService;

    @GetMapping
    @Operation(summary = "Xem thông tin hồ sơ của tài khoản đang đăng nhập")
    public ResponseEntity<ApiResponse<UserDTO>> getMyProfile() {
        UserDTO user = authService.getCurrentUserProfile();
        return ResponseEntity.ok(ApiResponse.success(user, "Lấy thông tin hồ sơ thành công!"));
    }

    @PutMapping
    @Operation(summary = "Cập nhật họ tên, số điện thoại, địa chỉ giao hàng")
    public ResponseEntity<ApiResponse<UserDTO>> updateMyProfile(@RequestBody UserDTO request) {
        UserDTO updated = userService.updateProfile(request);
        return ResponseEntity.ok(ApiResponse.success(updated, "Cập nhật hồ sơ thành công!"));
    }
}
