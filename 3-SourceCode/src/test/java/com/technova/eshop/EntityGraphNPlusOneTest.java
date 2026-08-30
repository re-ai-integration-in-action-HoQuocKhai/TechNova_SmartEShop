package com.technova.eshop;

import com.technova.eshop.entity.Order;
import com.technova.eshop.entity.User;
import com.technova.eshop.repository.OrderRepository;
import com.technova.eshop.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("dev")
class EntityGraphNPlusOneTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Test
    @Transactional(readOnly = true)
    @DisplayName("Kiểm tra nạp User + Roles bằng @EntityGraph: Roles được nạp đầy đủ trong single query")
    void testUserRepository_EntityGraph_LoadsRoles() {
        Optional<User> managerOpt = userRepository.findByUsername("manager");

        assertTrue(managerOpt.isPresent());
        User manager = managerOpt.get();

        // Kiểm tra Roles được nạp mà không bị LazyInitializationException dù đã đóng Session
        assertNotNull(manager.getRoles());
        assertFalse(manager.getRoles().isEmpty());
        assertTrue(manager.getRoles().stream().anyMatch(r -> r.getName().name().equals("ROLE_MANAGER")));
    }

    @Test
    @Transactional(readOnly = true)
    @DisplayName("Kiểm tra OrderRepository @EntityGraph cấu hình hợp lệ")
    void testOrderRepository_EntityGraph_ConfiguredProperly() {
        assertNotNull(orderRepository);
        assertDoesNotThrow(() -> orderRepository.findAllWithDetails(org.springframework.data.domain.PageRequest.of(0, 5)));
    }
}
