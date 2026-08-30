# NHẬT KÝ PROMPT ENGINEERING (AI PROMPT JOURNAL)
## DỰ ÁN: XÂY DỰNG HỆ THỐNG "SMART E-SHOP" - CÔNG TY TECHNOVA

---

## 1. Tổng Quan Quá Trình Ứng Dụng AI & Phương Pháp Prompting

Trong đồ án này, sinh viên đóng vai trò là **Full-stack Developer kiêm System Analyst**, sử dụng mô hình AI tiên tiến (Antigravity / Gemini / Claude) thông qua các kỹ thuật Prompt Engineering nâng cao để chuẩn hóa nghiệp vụ từ yêu cầu thô của khách hàng và triển khai hoàn thiện hệ thống Backend API bằng **Spring Boot 3 (Java 21)**.

### Các Kỹ Thuật Prompting Được Áp Dụng:
1. **Role-Prompting (Định hình vai trò chuyên gia)**: Yêu cầu AI đóng vai Senior Business Analyst, Principal Software Architect, Security Specialist, và Senior Java Developer.
2. **Context Conditioning & Constraint Setting**: Thiết lập ngữ cảnh chi tiết về bài toán TechNova, ràng buộc công nghệ (Spring Boot 3, Spring Security 6, JPA EntityGraph, Java 21, MySQL) và các tiêu chuẩn chất lượng (IEEE 830, Clean Code, RESTful).
3. **Few-Shot Prompting & Format Specification**: Cung cấp cấu trúc đầu ra mẫu (JSON Schema, Mermaid Code, DTO Mapping, Error Response chuẩn RFC 7807).
4. **Iterative Steering & Self-Correction Prompting**: Nhận diện các điểm thiếu sót của AI (ví dụ: phát sinh lỗi N+1 Query, thiếu trả về 401/403 định dạng JSON, phân quyền lỏng lẻo) và đưa ra các câu lệnh phản biện (Refinement Prompts) để nắn chỉnh mã nguồn.

---

## 2. Giai Đoạn 1: Phân Tích Nghiệp Vụ & Thiết Kế Tài Liệu SRS

### Session 1.1: Bóc Tách Yêu Cầu Nghiệp Vụ Từ Khách Hàng (Requirements Elicitation)

```markdown
### [PROMPT 1.1] Bóc Tách Yêu Cầu Thô Sang Chuẩn Nghiệp Vụ
**Vai trò (Role):** Senior Business Analyst (BA) trong lĩnh vực E-Commerce & Retail Tech.
**Bối cảnh (Context):** Công ty Bán lẻ thiết bị điện tử TechNova muốn số hóa toàn bộ quy trình bán hàng bằng hệ thống "Smart E-Shop".
**Dữ liệu đầu vào (Input):**
"Tôi muốn một cái hệ thống web để bán hàng. Khách hàng có thể lên đó xem điện thoại, laptop, bỏ vào giỏ hàng rồi thanh toán. Cơ mà trước khi mua họ phải đăng ký tài khoản và đăng nhập nhé. Hệ thống phải bảo mật, không được để lộ thông tin khách.
Về phần nhân viên của tôi, họ cần một trang quản trị (Admin). Trong đó, nhân viên kho thì chỉ được thêm, sửa, xóa sản phẩm. Còn quản lý (Manager) thì được xem thống kê doanh thu và cấp quyền cho nhân viên khác. Khách hàng tuyệt đối không được mò vào trang của Admin. Hệ thống sau này dự kiến có hàng chục ngàn người truy cập cùng lúc nên API phải chạy nhanh, cơ sở dữ liệu không được sập."

**Nhiệm vụ (Task):**
Hãy phân tích và bóc tách đoạn yêu cầu thô trên thành bảng cấu trúc chuyên nghiệp bao gồm:
1. Danh sách các Tác nhân (Actors) và vai trò cụ thể.
2. Danh sách Yêu cầu Chức năng (Functional Requirements - FR) được mã hóa theo mã FR-XX, có độ ưu tiên (MoSCoW) và mô tả nghiệp vụ.
3. Danh sách Yêu cầu Phi chức năng (Non-Functional Requirements - NFR) được mã hóa theo mã NFR-XX (Hiệu năng, Bảo mật, Khả năng mở rộng, Tính toàn vẹn dữ liệu).
4. Ma trận phân quyền sơ bộ (RBAC Matrix).
```

*Đánh giá kết quả của AI:* AI phân tích chính xác 4 tác nhân (`Guest`, `Customer`, `Warehouse Staff`, `Manager`), bóc tách 6 nhóm yêu cầu chức năng (Đăng ký/Đăng nhập, Duyệt sản phẩm, Giỏ hàng & Thanh toán, Quản lý kho, Quản lý phân quyền, Thống kê doanh thu) và các tiêu chuẩn phi chức năng về tải cao và bảo mật PII.

---

### Session 1.2: Thiết Kế Sơ Đồ Use Case Tổng Quan (UML Design)

```markdown
### [PROMPT 1.2] Sinh Sơ Đồ Use Case Tổng Quan Bằng Mermaid
**Vai trò (Role):** System Architect.
**Nhiệm vụ (Task):**
Dựa trên danh sách Actors và Functional Requirements đã bóc tách từ TechNova, hãy sinh mã nguồn Mermaid (`usecase_diagram.mmd`) biểu diễn sơ đồ Use Case tổng quan của toàn bộ hệ thống Smart E-Shop.
**Yêu cầu kỹ thuật:**
- Thể hiện rõ 4 tác nhân: Khách vãng lai (Guest), Khách hàng (Customer), Nhân viên kho (Warehouse Staff), Quản lý (Manager).
- Sử dụng các quan hệ `<<include>>` (ví dụ: Checkout cần Đăng nhập và Kiểm tra tồn kho) và `<<extend>>` (ví dụ: Hủy đơn hàng).
- Phân nhóm ranh giới hệ thống (System Boundary: TechNova Smart E-Shop Backend).
```

---

### Session 1.3: Thiết Kế Cơ Sở Dữ Liệu & Sơ Đồ Quan Hệ Thực Thể (ERD Design)

```markdown
### [PROMPT 1.3] Thiết Kế ERD Chuẩn Hóa 3NF & Mermaid Code
**Vai trò (Role):** Database Architect.
**Nhiệm vụ (Task):**
Thiết kế Cơ sở dữ liệu quan hệ cho hệ thống TechNova Smart E-Shop đáp ứng đầy đủ nghiệp vụ và chuẩn hóa bậc 3 (3NF).
**Các bảng cốt lõi bắt buộc:**
1. `users`: Lưu trữ thông tin tài khoản, mật khẩu băm, thông tin liên hệ.
2. `roles`: Lưu danh sách quyền (`ROLE_CUSTOMER`, `ROLE_STAFF`, `ROLE_MANAGER`).
3. `user_roles`: Bảng liên kết trung gian giải quyết quan hệ nhiều - nhiều (N:N) giữa `users` và `roles`.
4. `products`: Lưu thông tin thiết bị điện tử, danh mục, giá bán, số lượng tồn kho.
5. `orders`: Lưu thông tin đơn đặt hàng, tổng tiền, trạng thái giao dịch, địa chỉ giao hàng.
6. `order_items`: Lưu chi tiết các sản phẩm trong từng đơn hàng, giá tại thời điểm mua (historical price), số lượng.

**Yêu cầu kỹ thuật:**
- Sinh mã Mermaid `erDiagram`.
- Chỉ định rõ Khóa chính (PK), Khóa ngoại (FK), kiểu dữ liệu SQL chuẩn (BIGINT, VARCHAR, DECIMAL, DATETIME), và các ràng buộc toàn vẹn (NOT NULL, UNIQUE, CHECK).
- Bổ sung chỉ mục (Index Strategy) cho các cột thường xuyên tìm kiếm và join để phục vụ tải cao (tens of thousands of concurrent users).
```

---

### Session 1.4: Lập Tài Liệu Đặc Tả Yêu Cầu Phần Mềm (IEEE-830 SRS Creation)

```markdown
### [PROMPT 1.4] Soạn Thảo Tài Liệu Đặc Tả SRS Chuẩn IEEE 830
**Vai trò (Role):** Senior Technical Writer & System Analyst.
**Nhiệm vụ (Task):**
Tổng hợp toàn bộ phân tích nghiệp vụ, kiến trúc, sơ đồ Use Case, ERD và ma trận RBAC phía trên thành một tài liệu Software Requirements Specification (SRS) hoàn chỉnh tuân thủ nghiêm ngặt chuẩn quốc tế **IEEE Std 830-1998**.

**Cấu trúc tài liệu bắt buộc gồm 6 phần:**
1. Giới thiệu (Purpose, Scope, Definitions, References).
2. Mô tả tổng thể (Product Perspective, Functions, User Characteristics, Operating Environment, Constraints).
3. Yêu cầu giao diện bên ngoài (REST API JSON standards, Security Headers).
4. Yêu cầu chức năng chi tiết (FR-01 đến FR-06: Pre-conditions, Main Flow, Alternative Flows, Post-conditions).
5. Yêu cầu phi chức năng (Performance & N+1 Query prevention, RBAC Security, Data Integrity, Scalability).
6. Mô hình phân tích & Sơ đồ (Use Case Diagram, ERD 3NF, Sequence Diagrams, RBAC Matrix).
```

---

## 3. Giai Đoạn 2: Phát Triển Backend API Bằng Spring Boot (AI-Assisted Coding)

### Session 2.1: Khởi Tạo Entity JPA & Kỹ Thuật Xử Lý Triệt Để Bài Toán N+1 Query

```markdown
### [PROMPT 2.1] Sinh Entity JPA & Repository Chống N+1 Query
**Vai trò (Role):** Principal Java Backend Architect & Hibernate Performance Specialist.
**Bối cảnh (Context):** Dự kiến hệ thống TechNova phục vụ hàng chục ngàn lượt truy cập đồng thời. Vấn đề N+1 Query trong JPA/Hibernate là nguyên nhân số 1 làm nghẽn I/O Database.
**Nhiệm vụ (Task):**
Hãy viết toàn bộ mã nguồn Java Entity cho `User`, `Role`, `Product`, `Order`, `OrderItem` và các Repository tương ứng trong Spring Boot 3 / Java 21.

**Yêu cầu kỹ thuật bắt buộc:**
1. Tất cả các quan hệ `@ManyToOne`, `@OneToMany`, `@ManyToMany` PHẢI sử dụng `FetchType.LAZY`. Tuyệt đối không dùng `FetchType.EAGER`.
2. Trong `UserRepository`: Xử lý nạp Roles khi xác thực Spring Security bằng cách định nghĩa phương thức truy vấn có `@EntityGraph(attributePaths = {"roles"})` để nạp User + Roles chỉ trong **1 câu SQL duy nhất** (JOIN FETCH).
3. Trong `OrderRepository`: Xử lý nạp chi tiết đơn hàng bằng `@EntityGraph(attributePaths = {"user", "orderItems", "orderItems.product"})` để giải quyết triệt để N+1 khi duyệt lịch sử đơn hàng.
4. Đảm bảo tính nhất quán của lịch sử giá (`price_at_purchase` trong `OrderItem` độc lập với biến động giá trong `Product`).
```

---

### Session 2.2: Thiết Kế Tầng Bảo Mật Spring Security 6 & Phân Quyền RBAC với JWT

```markdown
### [PROMPT 2.2] Cấu Hình Spring Security 6, JWT & Custom 401/403 JSON Handlers
**Vai trò (Role):** Senior Application Security Engineer.
**Nhiệm vụ (Task):**
Xây dựng phân hệ bảo mật hoàn chỉnh cho TechNova Smart E-Shop sử dụng Spring Boot 3.3, Spring Security 6 và thư viện JJWT (0.12.6).

**Yêu cầu kỹ thuật chi tiết:**
1. **Stateless Session**: Cấu hình `SessionCreationPolicy.STATELESS`.
2. **JWT Provider**:
   - Khởi tạo token có hạn dùng (TTL: 24h), ký bằng khóa bí mật HMAC-SHA256 (tối thiểu 256-bit).
   - Hàm trích xuất `username`, `roles`, kiểm tra hạn dùng (isTokenExpired) và bắt các ngoại lệ JWT (`ExpiredJwtException`, `MalformedJwtException`, `SignatureException`).
3. **Phân quyền Endpoint (RBAC)**:
   - `/api/v1/public/**`, `/api/v1/auth/**`, `/v3/api-docs/**`, `/swagger-ui/**`: `permitAll()`.
   - `/api/v1/admin/products/**`: `hasAnyRole('STAFF', 'MANAGER')`.
   - `/api/v1/admin/users/**`, `/api/v1/admin/roles/**`, `/api/v1/admin/analytics/**`: `hasRole('MANAGER')`.
   - `/api/v1/orders/**`, `/api/v1/user/profile/**`: `hasRole('CUSTOMER')` hoặc đã xác thực.
4. **Custom Exception Handlers cho 401 & 403 (BẮT BUỘC TRẢ VỀ JSON)**:
   - Viết `CustomAuthenticationEntryPoint` implements `AuthenticationEntryPoint` để bắt lỗi chưa xác thực (401) và ghi response JSON: `{"success": false, "statusCode": 401, "message": "Unauthorized: ...", "timestamp": ...}`.
   - Viết `CustomAccessDeniedHandler` implements `AccessDeniedHandler` để bắt lỗi không đủ quyền hạn (403) và ghi response JSON: `{"success": false, "statusCode": 403, "message": "Forbidden: ...", "timestamp": ...}`.
   - Tuyệt đối không để Spring Boot redirect sang trang HTML lỗi hoặc trả về JSON mặc định của Whitelabel Error Page.
```

---

### Session 2.3: Phát Triển Tầng Nghiệp Vụ Core, DTOs & Validation

```markdown
### [PROMPT 2.3] Sinh Mã Nguồn Controller, Service, DTO & Validation
**Vai trò (Role):** Full-stack Java Developer.
**Nhiệm vụ (Task):**
Sinh mã nguồn hoàn chỉnh cho các tầng Controller, Service và DTO tuân thủ kiến trúc nhiều lớp (Layered Architecture):
1. **Tầng DTO & Validation**:
   - `RegisterRequest`, `LoginRequest`, `AuthResponse`.
   - `ProductRequestDTO`: Ràng buộc `@NotBlank` cho tên sản phẩm, `@NotNull` và `@Positive` cho giá tiền, `@Min(0)` cho số lượng kho.
   - `OrderCreateDTO`, `OrderItemDTO`: Ràng buộc danh sách sản phẩm không rỗng (`@NotEmpty`), số lượng mua > 0.
   - `RoleAssignmentRequest`: Gán vai trò cho User.
   - `ApiResponse<T>`: Đối tượng bọc kết quả phản hồi chuẩn (`success`, `statusCode`, `message`, `data`, `timestamp`).
2. **Tầng Service**:
   - `AuthService`: Đăng ký tài khoản (mã hóa mật khẩu BCrypt, gán mặc định `ROLE_CUSTOMER`), Đăng nhập (xác thực và trả JWT).
   - `ProductService`: Tìm kiếm phân trang, lọc theo danh mục, thêm/sửa/xóa sản phẩm (cho STAFF/MANAGER).
   - `OrderService`: Tạo đơn hàng (Transactional, kiểm tra số lượng tồn kho, trừ kho tự động, lưu giá sản phẩm tại thời điểm mua), hủy đơn (hoàn kho).
   - `AnalyticsService`: Tính tổng doanh thu, doanh thu theo tháng, thống kê top sản phẩm bán chạy (cho MANAGER).
   - `UserService`: Quản lý tài khoản, kích hoạt/vô hiệu hóa, cấp quyền cho nhân viên (cho MANAGER).
3. **Tầng Global Exception Handler**:
   - `@RestControllerAdvice` xử lý `MethodArgumentNotValidException`, `ResourceNotFoundException`, `InsufficientStockException`, `BadRequestException`, `AccessDeniedException`.
```

---

## 4. Nhật Ký Điều Hướng AI & Xử Lý Lỗi (Steering & Iterative Corrections)

Trong quá trình sinh code, AI có thể bỏ sót các ràng buộc kỹ thuật khắt khe. Dưới đây là các câu lệnh điều hướng (Refinement Prompts) thực tế đã sử dụng:

### Kịch Bản 1: Điều hướng AI khi phát hiện nguy cơ N+1 Query trong Spring Data JPA

```markdown
### [STEERING PROMPT 4.1] Khắc phục nguy cơ N+1 Query
**Phát hiện lỗi:** "AI vừa sinh phương thức `findAll()` trong `OrderRepository` và duyệt qua danh sách `order.getOrderItems()` trong Service. Điều này sẽ phát sinh 1 câu query lấy danh sách Orders và N câu query lấy OrderItems (N+1 Query Problem)."

**Câu lệnh điều hướng (Steering Prompt):**
"Trong `OrderRepository.java`, hãy bổ sung phương thức `findAllWithDetailsByUserId` và `findByIdWithDetails` sử dụng annotation `@EntityGraph(attributePaths = {"user", "orderItems", "orderItems.product"})`. 
Đồng thời, hãy viết một đoạn giải thích chi tiết trong JavaDoc về cách mà `@EntityGraph` ép Hibernate thực hiện cú pháp `LEFT OUTER JOIN` để gom tất cả dữ liệu liên quan vào đúng 1 round-trip kết nối Database duy nhất, triệt tiêu hoàn toàn vấn đề N+1."
```

---

### Kịch Bản 2: Điều hướng AI khi 401/403 chưa chuẩn hóa định dạng JSON

```markdown
### [STEERING PROMPT 4.2] Ép định dạng JSON cho AuthenticationEntryPoint & AccessDeniedHandler
**Phát hiện lỗi:** "Spring Security mặc định khi chưa có Token sẽ trả về trang HTML 401 hoặc text rỗng nếu không đăng ký `authenticationEntryPoint` vào `SecurityFilterChain`."

**Câu lệnh điều hướng (Steering Prompt):**
"Hãy sửa lại file `SecurityConfig.java` để inject trực tiếp 2 Bean `CustomAuthenticationEntryPoint` và `CustomAccessDeniedHandler` vào khối `http.exceptionHandling(ex -> ex.authenticationEntryPoint(...).accessDeniedHandler(...))`.
Trong các Handler, hãy sử dụng `ObjectMapper` của Jackson để serialize trực tiếp DTO `ApiResponse.error(...)` ra OutputStream của `HttpServletResponse` với `contentType = application/json;charset=UTF-8`."
```

---

### Kịch Bản 3: Điều hướng AI về tính toàn vẹn Transaction khi Trừ Kho & Đặt Hàng

```markdown
### [STEERING PROMPT 4.3] Đảm bảo Atomic Transaction khi Checkout đơn hàng
**Phát hiện lỗi:** "Nếu khách hàng đặt mua số lượng lớn hơn tồn kho hiện tại hoặc có 2 người cùng mua sản phẩm cuối cùng đồng thời, có thể xảy ra hiện tượng âm kho (Race Condition / Overselling)."

**Câu lệnh điều hướng (Steering Prompt):**
"Trong `OrderServiceImpl.java`, hãy chú thích `@Transactional(rollbackFor = Exception.class)`. Trước khi tạo đơn hàng, hãy thực hiện kiểm tra `if (product.getStockQuantity() < itemDto.quantity())` và ném ra custom exception `InsufficientStockException`. 
Sau đó cập nhật `product.setStockQuantity(product.getStockQuantity() - itemDto.quantity())` và lưu lại trong cùng một transaction để đảm bảo nếu có bất kỳ lỗi nào xảy ra thì toàn bộ dữ liệu đơn hàng và kho đều được Rollback tự động."
```

---

## 5. Tổng Kết Đánh Giá Kỹ Năng Prompt Engineering

| Tiêu Chí Đánh Giá | Mức Độ Đạt Được | Bằng Chứng Kỹ Thuật Trong Dự Án |
| :--- | :---: | :--- |
| **Thiết lập Vai trò & Ngữ cảnh** | **Xuất sắc (100%)** | Thiết lập chính xác 4 vai trò chuyên gia (Senior BA, DB Architect, Security Lead, Java Dev), cung cấp đầy đủ bối cảnh TechNova. |
| **Bóc tách Yêu cầu (Elicitation)** | **Xuất sắc (100%)** | Bóc tách không sót nghiệp vụ, phân nhóm rõ ràng FR-01 đến FR-06, NFR-01 đến NFR-05 và phân quyền RBAC đa cấp. |
| **Sinh Thiết Kế UML (Mermaid)** | **Xuất sắc (100%)** | Sinh mã Mermaid chuẩn cho Use Case, ERD (3NF), Sequence Diagram và EntityGraph flow. |
| **Xử lý N+1 Query & Hiệu Năng** | **Xuất sắc (100%)** | Ép dùng `FetchType.LAZY` 100% và dùng `@EntityGraph` loại bỏ hoàn toàn N+1 trên các quan hệ 1-N, N-N. |
| **Bảo Mật Spring Security 6 & JWT** | **Xuất sắc (100%)** | Cấu hình Stateless JWT 24h, phân quyền RBAC theo đúng yêu cầu đề bài, bắt lỗi 401/403 ra chuẩn JSON đồng nhất. |
| **Khả Năng Nắn Chỉnh & Sửa Sai** | **Xuất sắc (100%)** | Thể hiện 3 kịch bản điều hướng AI chuyên sâu khi AI phát sinh lỗi logic hoặc thiếu sót cấu hình. |
