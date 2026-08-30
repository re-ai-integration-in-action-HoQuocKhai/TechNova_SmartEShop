package com.technova.eshop.service;

import com.technova.eshop.dto.PageResponse;
import com.technova.eshop.dto.RoleAssignmentRequest;
import com.technova.eshop.dto.UserDTO;
import org.springframework.data.domain.Pageable;

public interface UserService {
    PageResponse<UserDTO> getAllUsers(Pageable pageable);
    UserDTO getUserById(Long id);
    UserDTO assignRoles(Long userId, RoleAssignmentRequest request);
    UserDTO updateUserStatus(Long userId, boolean active);
    UserDTO updateProfile(UserDTO request);
}
