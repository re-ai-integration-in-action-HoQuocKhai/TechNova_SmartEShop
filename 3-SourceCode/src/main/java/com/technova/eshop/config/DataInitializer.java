package com.technova.eshop.config;

import com.technova.eshop.entity.Product;
import com.technova.eshop.entity.Role;
import com.technova.eshop.entity.RoleName;
import com.technova.eshop.entity.User;
import com.technova.eshop.repository.ProductRepository;
import com.technova.eshop.repository.RoleRepository;
import com.technova.eshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Set;

/**
 * Khởi tạo dữ liệu mẫu (Roles, Admin/Staff/Customer accounts, và các sản phẩm điện tử) khi chạy lần đầu.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        log.info("================================================================================");
        log.info("[DATA INITIALIZER] Bắt đầu kiểm tra và nạp dữ liệu khởi tạo TechNova Smart E-Shop...");
        log.info("================================================================================");

        // 1. Khởi tạo Roles nếu chưa có
        Role roleCustomer = initRoleIfNotExist(RoleName.ROLE_CUSTOMER, "Khách hàng mua sắm trực tuyến");
        Role roleStaff = initRoleIfNotExist(RoleName.ROLE_STAFF, "Nhân viên quản lý kho hàng và sản phẩm");
        Role roleManager = initRoleIfNotExist(RoleName.ROLE_MANAGER, "Quản lý cấp cao - Xem doanh thu và cấp quyền");

        // 2. Khởi tạo tài khoản mẫu
        initUserIfNotExist("manager", "manager@technova.vn", "password123", "Nguyễn Văn Giám Đốc", "0901234567", "Hà Nội", Set.of(roleManager, roleStaff));
        initUserIfNotExist("staff", "staff@technova.vn", "password123", "Trần Thủ Kho", "0912345678", "Đà Nẵng", Set.of(roleStaff));
        initUserIfNotExist("customer1", "customer1@gmail.com", "password123", "Lê Khách Hàng", "0987654321", "TP. Hồ Chí Minh", Set.of(roleCustomer));
        initUserIfNotExist("customer2", "customer2@gmail.com", "password123", "Phạm Mua Sắm", "0977112233", "Cần Thơ", Set.of(roleCustomer));

        // 3. Khởi tạo danh mục sản phẩm điện tử mẫu
        if (productRepository.count() == 0) {
            log.info("[DATA INITIALIZER] Nạp danh sách thiết bị điện tử mẫu...");

            productRepository.save(Product.builder()
                    .name("iPhone 15 Pro Max 256GB Titan Tự Nhiên")
                    .description("Điện thoại Apple cao cấp nhất với chip A17 Pro, khung viền Titan chuẩn hàng không vũ trụ.")
                    .price(new BigDecimal("29990000"))
                    .stockQuantity(50)
                    .category("PHONE")
                    .imageUrl("https://images.unsplash.com/photo-1695048133142-1a20484d2569")
                    .active(true)
                    .build());

            productRepository.save(Product.builder()
                    .name("Samsung Galaxy S24 Ultra 512GB AI Phone")
                    .description("Siêu phẩm tích hợp Galaxy AI đột phá, khung viền Titan và camera zoom 100x đỉnh cao.")
                    .price(new BigDecimal("31490000"))
                    .stockQuantity(40)
                    .category("PHONE")
                    .imageUrl("https://images.unsplash.com/photo-1610945265064-0e34e5519bbf")
                    .active(true)
                    .build());

            productRepository.save(Product.builder()
                    .name("MacBook Pro 14 M3 Pro (18GB RAM / 512GB SSD)")
                    .description("Laptop chuyên nghiệp dành cho Developer và Creator, màn hình Liquid Retina XDR 120Hz.")
                    .price(new BigDecimal("49990000"))
                    .stockQuantity(25)
                    .category("LAPTOP")
                    .imageUrl("https://images.unsplash.com/photo-1517336714731-489689fd1ca8")
                    .active(true)
                    .build());

            productRepository.save(Product.builder()
                    .name("Dell XPS 15 9530 Core i7-13700H / RTX 4050")
                    .description("Laptop mỏng nhẹ hiệu năng cao chuẩn doanh nhân, màn hình OLED 3.5K cảm ứng.")
                    .price(new BigDecimal("42500000"))
                    .stockQuantity(15)
                    .category("LAPTOP")
                    .imageUrl("https://images.unsplash.com/photo-1588872657578-7efd1f1555ed")
                    .active(true)
                    .build());

            productRepository.save(Product.builder()
                    .name("Tai nghe Bluetooth Sony WH-1000XM5")
                    .description("Tai nghe chống ồn chủ động hàng đầu thế giới với bộ xử lý Integrated Processor V1.")
                    .price(new BigDecimal("7990000"))
                    .stockQuantity(60)
                    .category("ACCESSORY")
                    .imageUrl("https://images.unsplash.com/photo-1505740420928-5e560c06d30e")
                    .active(true)
                    .build());

            productRepository.save(Product.builder()
                    .name("Củ sạc nhanh Anker Prime 67W GaN 3 cổng")
                    .description("Sạc đa năng công nghệ GaN thế giới, hỗ trợ sạc nhanh đồng thời Laptop và Smartphone (Hàng sắp hết!).")
                    .price(new BigDecimal("890000"))
                    .stockQuantity(3) // Mẫu tồn kho thấp <= 5 để test chức năng low-stock
                    .category("ACCESSORY")
                    .imageUrl("https://images.unsplash.com/photo-1583863788434-e58a36330cf0")
                    .active(true)
                    .build());

            log.info("[DATA INITIALIZER] Đã nạp 6 sản phẩm điện tử mẫu thành công!");
        }

        log.info("================================================================================");
        log.info("[DATA INITIALIZER HOÀN TẤT] Hệ thống TechNova Smart E-Shop đã sẵn sàng hoạt động!");
        log.info("  * Tài khoản Manager : username='manager',   password='password123'");
        log.info("  * Tài khoản Staff   : username='staff',     password='password123'");
        log.info("  * Tài khoản Customer: username='customer1', password='password123'");
        log.info("================================================================================");
    }

    private Role initRoleIfNotExist(RoleName name, String description) {
        return roleRepository.findByName(name)
                .orElseGet(() -> roleRepository.save(new Role(name, description)));
    }

    private void initUserIfNotExist(String username, String email, String rawPassword, String fullName, String phone, String address, Set<Role> roles) {
        if (!userRepository.existsByUsername(username)) {
            User user = User.builder()
                    .username(username)
                    .email(email)
                    .password(passwordEncoder.encode(rawPassword))
                    .fullName(fullName)
                    .phone(phone)
                    .address(address)
                    .active(true)
                    .roles(roles)
                    .build();
            userRepository.save(user);
            log.info("[DATA INITIALIZER] Đã tạo tài khoản mẫu: username={}, roles={}", username, roles.stream().map(r -> r.getName().name()).toList());
        }
    }
}
