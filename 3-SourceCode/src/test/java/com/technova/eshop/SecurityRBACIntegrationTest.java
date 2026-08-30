package com.technova.eshop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class SecurityRBACIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Truy cập endpoint công khai không cần Token -> 200 OK")
    void testPublicProducts_PermitAll() throws Exception {
        mockMvc.perform(get("/api/v1/public/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }

    @Test
    @DisplayName("Truy cập endpoint bảo vệ khi chưa đăng nhập -> 401 Unauthorized dạng JSON")
    void testAdminEndpoint_Unauthenticated_Returns401Json() throws Exception {
        mockMvc.perform(get("/api/v1/admin/users"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.statusCode").value(401))
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    @WithMockUser(username = "customer1", roles = {"CUSTOMER"})
    @DisplayName("Khách hàng (CUSTOMER) cố tình truy cập trang Admin Users -> 403 Forbidden dạng JSON")
    void testAdminUsers_CustomerForbidden_Returns403Json() throws Exception {
        mockMvc.perform(get("/api/v1/admin/users"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.statusCode").value(403))
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    @WithMockUser(username = "staff1", roles = {"STAFF"})
    @DisplayName("Nhân viên kho (STAFF) xem danh sách sản phẩm admin -> 200 OK")
    void testAdminProducts_StaffAccess_Returns200() throws Exception {
        mockMvc.perform(get("/api/v1/admin/products/low-stock"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }

    @Test
    @WithMockUser(username = "manager1", roles = {"MANAGER"})
    @DisplayName("Quản lý (MANAGER) xem dashboard doanh thu -> 200 OK")
    void testAdminAnalytics_ManagerAccess_Returns200() throws Exception {
        mockMvc.perform(get("/api/v1/admin/analytics/revenue"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
