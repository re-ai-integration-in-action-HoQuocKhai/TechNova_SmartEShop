package com.technova.eshop.controller;

import com.technova.eshop.dto.*;
import com.technova.eshop.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * Controller quản lý tài khoản và phân quyền người dùng (CHỈ DÀNH CHO MANAGER).
 */
@RestController
@RequestMapping("/api/v1/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('MANAGER')")
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "4. Admin Users Management API", description = "Quản trị người dùng & Phân quyền RBAC (CHỈ DÀNH CHO MANAGER)")
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    @Operation(summary = "Xem danh sách toàn bộ tài khoản người dùng và vai trò (Phân trang)")
    public ResponseEntity<ApiResponse<PageResponse<UserDTO>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        PageResponse<UserDTO> response = userService.getAllUsers(pageable);
        return ResponseEntity.ok(ApiResponse.success(response, "Lấy danh sách người dùng thành công!"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Xem thông tin chi tiết một tài khoản người dùng theo ID")
    public ResponseEntity<ApiResponse<UserDTO>> getUserById(@PathVariable Long id) {
        UserDTO user = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponse.success(user, "Lấy chi tiết người dùng thành công!"));
    }

    @PutMapping("/{id}/roles")
    @Operation(summary = "Cấp quyền hoặc thay đổi vai trò (Roles) cho nhân viên khác")
    public ResponseEntity<ApiResponse<UserDTO>> assignRoles(
            @PathVariable Long id,
            @Valid @RequestBody RoleAssignmentRequest request
    ) {
        UserDTO updated = userService.assignRoles(id, request);
        return ResponseEntity.ok(ApiResponse.success(updated, "Cấp quyền cho người dùng thành công!"));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Khóa hoặc Mở khóa tài khoản người dùng")
    public ResponseEntity<ApiResponse<UserDTO>> updateUserStatus(
            @PathVariable Long id,
            @RequestBody UserStatusUpdateRequest request
    ) {
        UserDTO updated = userService.updateUserStatus(id, request.isActive());
        return ResponseEntity.ok(ApiResponse.success(updated, "Cập nhật trạng thái tài khoản thành công!"));
    }
}
