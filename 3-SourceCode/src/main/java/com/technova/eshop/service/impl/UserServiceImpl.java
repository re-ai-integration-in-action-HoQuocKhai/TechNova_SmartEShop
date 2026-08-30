package com.technova.eshop.service.impl;

import com.technova.eshop.dto.PageResponse;
import com.technova.eshop.dto.RoleAssignmentRequest;
import com.technova.eshop.dto.UserDTO;
import com.technova.eshop.entity.Role;
import com.technova.eshop.entity.RoleName;
import com.technova.eshop.entity.User;
import com.technova.eshop.exception.BadRequestException;
import com.technova.eshop.exception.ResourceNotFoundException;
import com.technova.eshop.repository.RoleRepository;
import com.technova.eshop.repository.UserRepository;
import com.technova.eshop.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    @Transactional(readOnly = true)
    public PageResponse<UserDTO> getAllUsers(Pageable pageable) {
        Page<User> users = userRepository.findAllWithRoles(pageable);
        return PageResponse.of(users.map(UserDTO::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng với id = " + id));
        return UserDTO.fromEntity(user);
    }

    @Override
    @Transactional
    public UserDTO assignRoles(Long userId, RoleAssignmentRequest request) {
        log.info("Manager thực hiện cấp quyền cho user id: {}, roles: {}", userId, request.getRoles());

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng với id = " + userId));

        Set<Role> updatedRoles = new HashSet<>();
        for (String roleStr : request.getRoles()) {
            try {
                RoleName roleName = RoleName.valueOf(roleStr.trim().toUpperCase());
                Role role = roleRepository.findByName(roleName)
                        .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy vai trò: " + roleStr));
                updatedRoles.add(role);
            } catch (IllegalArgumentException e) {
                throw new BadRequestException("Tên vai trò không hợp lệ: " + roleStr);
            }
        }

        user.setRoles(updatedRoles);
        User saved = userRepository.save(user);
        return UserDTO.fromEntity(saved);
    }

    @Override
    @Transactional
    public UserDTO updateUserStatus(Long userId, boolean active) {
        log.info("Cập nhật trạng thái hoạt động cho user id {}: active={}", userId, active);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng với id = " + userId));

        user.setActive(active);
        User saved = userRepository.save(user);
        return UserDTO.fromEntity(saved);
    }

    @Override
    @Transactional
    public UserDTO updateProfile(UserDTO request) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new BadRequestException("Chưa đăng nhập!");
        }

        User currentUser = userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng!"));

        if (request.getFullName() != null && !request.getFullName().isBlank()) {
            currentUser.setFullName(request.getFullName().trim());
        }
        if (request.getPhone() != null) {
            currentUser.setPhone(request.getPhone().trim());
        }
        if (request.getAddress() != null) {
            currentUser.setAddress(request.getAddress().trim());
        }

        User saved = userRepository.save(currentUser);
        return UserDTO.fromEntity(saved);
    }
}
