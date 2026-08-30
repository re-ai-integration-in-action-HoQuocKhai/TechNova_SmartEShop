# BỘ SƯU TẬP PROMPT MẪU (PROMPT TEMPLATES COLLECTION)
## DỰ ÁN WEB SERVICE TECHNOVA SMART E-SHOP

---

## 1. Mẫu Prompt Bóc Tách Yêu Cầu Nghiệp Vụ (Requirements Elicitation Template)

```markdown
Bạn là Senior Business Analyst kiêm Solution Architect.
Tôi có bản ghi chép yêu cầu thô từ khách hàng như sau:
"""
[DÁN ĐOẠN YÊU CẦU THÔ CỦA KHÁCH HÀNG VÀO ĐÂY]
"""

Hãy thực hiện phân tích có cấu trúc:
1. Xác định tất cả Tác nhân (Actors) và vai trò của họ.
2. Danh sách Functional Requirements (FR) theo cấu trúc: ID | Tên chức năng | Tác nhân | Mô tả chi tiết | Tiền điều kiện | Luồng chính | Hậu điều kiện | Độ ưu tiên (Must/Should/Could/Won't).
3. Danh sách Non-Functional Requirements (NFR) phân nhóm: Hiệu năng (Performance), Bảo mật (Security), Tính khả dụng (Availability), Khả năng mở rộng (Scalability).
4. Ma trận phân quyền (RBAC Matrix) mapping giữa Actor và Endpoint API.
```

---

## 2. Mẫu Prompt Sinh Sơ Đồ Mermaid UML & ERD (System Modeling Template)

```markdown
Bạn là chuyên gia mô hình hóa hệ thống (UML / Software Modeler).
Dựa trên danh sách các bảng dữ liệu: [Users, Roles, User_Roles, Products, Orders, Order_Items] và các nghiệp vụ bán lẻ trực tuyến, hãy:
1. Sinh mã nguồn Mermaid `erDiagram` chuẩn hóa bậc 3 (3NF).
2. Quy định rõ ràng kiểu dữ liệu SQL (BIGINT, VARCHAR, DECIMAL, DATETIME, INT, BOOLEAN).
3. Xác định khóa chính (PK), khóa ngoại (FK), và các quan hệ 1:1, 1:N, N:N.
4. Đưa ra khuyến nghị thiết lập Database Indexes để tối ưu hóa truy vấn cho hệ thống chịu tải cao (>10.000 concurrent users).
```

---

## 3. Mẫu Prompt Sinh JPA Entity & Xử Lý N+1 Query (Performance-First JPA Template)

```markdown
Bạn là Principal Java Backend Architect am hiểu sâu sắc về Hibernate & Spring Data JPA.
Hãy viết mã nguồn các lớp Entity và Repository trong Spring Boot 3 / Java 21 cho các bảng: [User, Role, Product, Order, OrderItem].

Yêu cầu kỹ thuật bắt buộc:
1. Áp dụng FetchType.LAZY 100% cho các annotation quan hệ: @ManyToOne, @OneToMany, @ManyToMany.
2. Sử dụng @EntityGraph trong Repository để nạp dữ liệu liên quan qua JOIN FETCH chỉ trong 1 câu SQL duy nhất khi cần thiết:
   - UserRepository: nạp User + Roles.
   - OrderRepository: nạp Order + User + OrderItems + Product.
3. Giải thích cơ chế Hibernate SQL sinh ra và so sánh hiệu năng giữa Eager fetching (N+1 queries) và EntityGraph (1 single query).
```

---

## 4. Mẫu Prompt Cấu Hình Spring Security 6 & JWT (Security & RBAC Template)

```markdown
Bạn là Chuyên gia Bảo mật Ứng dụng Web (Application Security Specialist).
Hãy cấu hình hệ thống bảo mật hoàn chỉnh cho ứng dụng Spring Boot 3.3 sử dụng Spring Security 6 và JWT (JJWT library):

Yêu cầu kỹ thuật:
1. Cấu hình Session Stateless.
2. JwtTokenProvider: Tạo token HMAC-SHA256 (256-bit secret), thời hạn 24h, trích xuất Claims/Roles, kiểm tra hạn token.
3. JwtAuthenticationFilter: Trích xuất Bearer token từ Authorization header, xác thực và nạp Authentication vào SecurityContextHolder.
4. CustomAuthenticationEntryPoint: Bắt ngoại lệ 401 Unauthorized và trả về JSON { "success": false, "statusCode": 401, "message": "...", "timestamp": ... }.
5. CustomAccessDeniedHandler: Bắt ngoại lệ 403 Forbidden và trả về JSON { "success": false, "statusCode": 403, "message": "...", "timestamp": ... }.
6. Phân quyền Endpoint:
   - Public: /api/v1/public/**, /api/v1/auth/**.
   - Nhân viên kho & Quản lý: /api/v1/admin/products/** (STAFF, MANAGER).
   - Quản lý cấp cao: /api/v1/admin/users/**, /api/v1/admin/analytics/** (MANAGER).
   - Khách hàng: /api/v1/orders/** (CUSTOMER).
```

---

## 5. Mẫu Prompt Xử Lý Transaction Đặt Hàng & Toàn Vẹn Tồn Kho (E-Commerce Checkout Logic Template)

```markdown
Bạn là Senior Java Developer chuyên về các hệ thống Transactional E-Commerce.
Hãy viết mã nguồn cho OrderService và OrderController thực hiện quy trình Đặt hàng (Checkout) đáp ứng các tiêu chí:
1. Đảm bảo tính toàn vẹn dữ liệu trong @Transactional(rollbackFor = Exception.class).
2. Kiểm tra tồn kho sản phẩm (Stock Validation), nếu không đủ thì ném InsufficientStockException.
3. Trừ số lượng tồn kho tự động.
4. Lưu giá bán sản phẩm tại thời điểm mua (historical price) vào bảng OrderItem để không bị ảnh hưởng nếu sản phẩm đổi giá sau này.
5. Hỗ trợ hủy đơn hàng và hoàn lại số lượng tồn kho tự động.
6. Xử lý Exception tập trung bằng @RestControllerAdvice.
```
