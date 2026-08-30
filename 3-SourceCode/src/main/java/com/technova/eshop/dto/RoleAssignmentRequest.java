package com.technova.eshop.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleAssignmentRequest {

    @NotEmpty(message = "Danh sách vai trò không được để trống")
    private Set<String> roles; // ROLE_CUSTOMER, ROLE_STAFF, ROLE_MANAGER
}
