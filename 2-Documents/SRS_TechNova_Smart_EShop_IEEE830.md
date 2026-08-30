# ĐẶC TẢ YÊU CẦU PHẦN MỀM (SOFTWARE REQUIREMENTS SPECIFICATION - SRS)
## HỆ THỐNG QUẢN LÝ BÁN HÀNG VÀ DỊCH VỤ WEB "TECHNOVA SMART E-SHOP"
### TIÊU CHUẨN IEEE STD 830-1998

---

## BẢNG THEO DÕI LỊCH SỬ THAY ĐỔI TÀI LIỆU

| Phiên Bản | Ngày Cập Nhật | Tác Giả / Vai Trò | Mô Tả Thay Đổi | Trạng Thái |
| :---: | :---: | :---: | :--- | :---: |
| **1.0.0** | 30/08/2026 | System Analyst & AI Integration Lead | Khởi tạo tài liệu SRS theo chuẩn IEEE 830 từ yêu cầu thô của TechNova | Phê duyệt |

---

## MỤC LỤC

1. [PHẦN 1: GIỚI THIỆU (INTRODUCTION)](#phần-1-giới-thiệu-introduction)
   - 1.1 Mục đích tài liệu (Purpose)
   - 1.2 Quy ước tài liệu (Document Conventions)
   - 1.3 Đối tượng sử dụng (Intended Audience)
   - 1.4 Phạm vi dự án (Project Scope)
   - 1.5 Tài liệu tham khảo (References)
2. [PHẦN 2: MÔ TẢ TỔNG QUAN (OVERALL DESCRIPTION)](#phần-2-mô-tả-tổng-quan-overall-description)
   - 2.1 Bối cảnh hệ thống (Product Perspective)
   - 2.2 Các chức năng chính (Product Functions)
   - 2.3 Các lớp người dùng & Đặc tính (User Classes and Characteristics)
   - 2.4 Môi trường vận hành (Operating Environment)
   - 2.5 Ràng buộc thiết kế và triển khai (Design & Implementation Constraints)
   - 2.6 Giả định và phụ thuộc (Assumptions & Dependencies)
3. [PHẦN 3: YÊU CẦU GIAO DIỆN BÊN NGOÀI (EXTERNAL INTERFACE REQUIREMENTS)](#phần-3-yêu-cầu-giao-diện-bên-ngoài-external-interface-requirements)
   - 3.1 Giao diện người dùng (User Interfaces)
   - 3.2 Giao diện phần mềm & Giao thức REST API (Software Interfaces)
   - 3.3 Chuẩn định dạng trao đổi dữ liệu (Data Format & Status Codes)
4. [PHẦN 4: YÊU CẦU CHỨC NĂNG CHI TIẾT (SPECIFIC FUNCTIONAL REQUIREMENTS)](#phần-4-yêu-cầu-chức-năng-chi-tiết-specific-functional-requirements)
   - 4.1 Phân hệ Xác thực & Quản lý Tài khoản (Authentication & Account Management)
   - 4.2 Phân hệ Quản lý Danh mục & Sản phẩm (Product Catalog Management)
   - 4.3 Phân hệ Đặt hàng & Quản lý Đơn hàng (Ordering & Order Lifecycle)
   - 4.4 Phân hệ Quản trị & Phân quyền RBAC (Administration & Role Assignment)
   - 4.5 Phân hệ Báo cáo & Thống kê Doanh thu (Revenue & Business Intelligence)
5. [PHẦN 5: YÊU CẦU PHI CHỨC NĂNG (NON-FUNCTIONAL REQUIREMENTS)](#phần-5-yêu-cầu-phi-chức-năng-non-functional-requirements)
   - 5.1 Hiệu năng & Giải quyết triệt để N+1 Query (Performance & N+1 Prevention)
   - 5.2 Bảo mật & Phân quyền RBAC (Security & RBAC Protection)
   - 5.3 Độ tin cậy & Tính toàn vẹn Transaction (Reliability & Data Consistency)
   - 5.4 Khả năng mở rộng (Scalability for 10k+ Concurrent Users)
6. [PHẦN 6: SƠ ĐỒ MÔ HÌNH HÓA KIẾN TRÚC (ARCHITECTURAL UML & MERMAID MODELS)](#phần-6-sơ-đồ-mô-hình-hóa-kiến-trúc-architectural-uml--mermaid-models)
   - 6.1 Sơ đồ Use Case tổng quan
   - 6.2 Sơ đồ thực thể liên kết cơ sở dữ liệu (ERD 3NF)
   - 6.3 Sơ đồ tuần tự xác thực JWT & Phân quyền RBAC
   - 6.4 Sơ đồ tuần tự tối ưu hóa truy vấn bằng JPA `@EntityGraph`

---

## PHẦN 1: GIỚI THIỆU (INTRODUCTION)

### 1.1 Mục đích tài liệu (Purpose)
Tài liệu Đặc tả Yêu cầu Phần mềm (SRS) này định nghĩa chi tiết toàn bộ các yêu cầu chức năng (Functional Requirements - FR) và yêu cầu phi chức năng (Non-Functional Requirements - NFR) cho hệ thống Web Service bán lẻ điện tử **"TechNova Smart E-Shop"**. Tài liệu đóng vai trò làm cơ sở kỹ thuật thống nhất giữa khách hàng TechNova, Đội ngũ Phân tích Nghiệp vụ (BA), Đội ngũ Phát triển Backend Spring Boot, và Đội ngũ Kiểm thử Phần mềm (QA).

### 1.2 Quy ước tài liệu (Document Conventions)
- Các yêu cầu chức năng được đánh mã tiền tố: `FR-XX` (Functional Requirement).
- Các yêu cầu phi chức năng được đánh mã tiền tố: `NFR-XX` (Non-Functional Requirement).
- Độ ưu tiên được chuẩn hóa theo quy tắc MoSCoW:
  - **MUST (Bắt buộc)**: Các tính năng cốt lõi bắt buộc phải có để hệ thống vận hành.
  - **SHOULD (Nên có)**: Các tính năng quan trọng nhưng không gây tê liệt hệ thống nếu chưa có ngay.
  - **COULD (Có thể có)**: Các tính năng mở rộng cải thiện trải nghiệm người dùng.
- Thuật ngữ bảo mật:
  - **RBAC (Role-Based Access Control)**: Kiểm soát truy cập dựa trên vai trò.
  - **JWT (JSON Web Token)**: Chuỗi mã hóa stateless phục vụ xác thực người dùng.
  - **N+1 Query Problem**: Lỗi phát sinh trong ORM/Hibernate khi nạp 1 entity cha dẫn đến N câu query phụ lấy entities con.

### 1.3 Đối tượng sử dụng (Intended Audience)
1. **Ban Giám đốc TechNova**: Đánh giá mức độ đáp ứng của hệ thống so với kỳ vọng kinh doanh.
2. **Backend Software Engineers**: Căn cứ xây dựng cơ sở dữ liệu, API, cấu hình bảo mật Spring Security 6 và tối ưu hóa truy vấn JPA.
3. **Frontend Developers**: Tích hợp các RESTful API endpoints với giao diện người dùng.
4. **QA/QC Engineers**: Xây dựng kịch bản kiểm thử chức năng và kiểm thử tải cao (Load Testing).

### 1.4 Phạm vi dự án (Project Scope)
Hệ thống **TechNova Smart E-Shop** cung cấp nền tảng Web Service Backend hoàn chỉnh phục vụ:
- Số hóa quy trình bán lẻ thiết bị điện tử (điện thoại thông minh, máy tính xách tay, phụ kiện công nghệ).
- Xóa bỏ hoàn toàn quy trình ghi chép thủ công bằng sổ sách và file Excel phân tán.
- Cung cấp cơ chế xác thực tập trung, bảo mật thông tin khách hàng, phân quyền truy cập đa cấp (Khách hàng, Nhân viên kho, Quản lý).
- Đảm bảo hiệu năng đáp ứng hàng chục ngàn lượt truy cập đồng thời mà không bị sập cơ sở dữ liệu.

### 1.5 Tài liệu tham khảo (References)
1. IEEE Std 830-1998: *IEEE Recommended Practice for Software Requirements Specifications*.
2. Spring Boot 3.3 Reference Documentation & Spring Security 6 Architecture Guide.
3. Jakarta Persistence API (JPA 3.1) Specification & Hibernate ORM 6 Performance Tuning Guide.
4. RFC 7519: *JSON Web Token (JWT) Standard*.

---

## PHẦN 2: MÔ TẢ TỔNG QUAN (OVERALL DESCRIPTION)

### 2.1 Bối cảnh hệ thống (Product Perspective)
Hệ thống là một giải pháp Web Service RESTful API độc lập, áp dụng kiến trúc hướng dịch vụ (Service-Oriented Architecture) với mô hình đa lớp (Controller - Service - Repository - Database). Hệ thống Backend đóng vai trò cung cấp dữ liệu và xử lý nghiệp vụ cho các ứng dụng Web Client (React/Angular) và Mobile App.

```
+─────────────────────────────────────────────────────────────────────────────────────────+
|                           KIẾN TRÚC TỔNG THỂ TECHNOVA SMART E-SHOP                      |
+─────────────────────────────────────────────────────────────────────────────────────────+
|                                                                                         |
|   [ WEB FRONTEND / MOBILE CLIENT / POSTMAN ]                                            |
|                        │                                                                |
|                        │ HTTPS / RESTful JSON Requests + Bearer JWT                     |
|                        ▼                                                                |
|   ┌─────────────────────────────────────────────────────────────────────────────────┐   |
|   │                  SPRING BOOT 3.3 BACKEND APPLICATION (JAVA 21)                  │   |
|   │                                                                                 │   |
|   │   ┌─────────────────────────────────────────────────────────────────────────┐   │   |
|   │   │ SECURITY LAYER (Spring Security 6 + JwtFilter + 401/403 JSON Handlers)  │   │   |
|   │   └────────────────────────────────────┬────────────────────────────────────┘   │   |
|   │                                        ▼                                        │   |
|   │   ┌─────────────────────────────────────────────────────────────────────────┐   │   |
|   │   │ REST CONTROLLER LAYER (@RestController + @Valid Validation)             │   │   |
|   │   └────────────────────────────────────┬────────────────────────────────────┘   │   |
|   │                                        ▼                                        │   |
|   │   ┌─────────────────────────────────────────────────────────────────────────┐   │   |
|   │   │ SERVICE BUSINESS LAYER (@Service + @Transactional Atomic Checkout)       │   │   |
|   │   └────────────────────────────────────┬────────────────────────────────────┘   │   |
|   │                                        ▼                                        │   |
|   │   ┌─────────────────────────────────────────────────────────────────────────┐   │   |
|   │   │ PERSISTENCE LAYER (Spring Data JPA + FetchType.LAZY + @EntityGraph)     │   │   |
|   │   └────────────────────────────────────┬────────────────────────────────────┘   │   |
|   └────────────────────────────────────────┼────────────────────────────────────────┘   |
|                                            │                                            |
|                                            ▼ (HikariCP Connection Pool)                 |
|   ┌─────────────────────────────────────────────────────────────────────────────────┐   |
|   │               MYSQL 8.0 / EMBEDDED H2 DATABASE (3NF RELATIONAL MODEL)           │   |
|   │   [ users ] ── [ user_roles ] ── [ roles ]                                      │   |
|   │   [ orders ] ── [ order_items ] ── [ products ]                                 │   |
|   └─────────────────────────────────────────────────────────────────────────────────┘   |
+─────────────────────────────────────────────────────────────────────────────────────────+
```

### 2.2 Các chức năng chính (Product Functions)
1. **Quản lý danh mục & Thiết bị điện tử**: Cho phép khách hàng tìm kiếm, lọc theo phân loại và xem thông tin chi tiết; nhân viên kho quản lý xuất nhập tồn.
2. **Xác thực & Bảo mật tài khoản**: Đăng ký, đăng nhập cấp phát token JWT có thời hạn, phân quyền dựa trên vai trò (RBAC).
3. **Giỏ hàng & Đặt hàng trực tuyến**: Khách hàng chọn mua sản phẩm, thanh toán đơn hàng với cơ chế trừ kho tự động và lưu lịch sử đơn hàng.
4. **Quản trị phân quyền**: Quản lý cấp cao gán quyền hoặc thu hồi quyền cho nhân viên khác.
5. **Thống kê & Báo cáo doanh thu**: Tổng hợp doanh thu, lượng đơn hàng theo tháng, và xếp hạng sản phẩm bán chạy nhất.

### 2.3 Các lớp người dùng & Đặc tính (User Classes and Characteristics)

| Lớp Người Dùng | Mô Tả & Đặc Tính Kỹ Năng | Quyền Hạn Trong Hệ Thống |
| :--- | :--- | :--- |
| **Khách Vãng Lai (Guest)** | Người dùng chưa đăng ký tài khoản hoặc chưa đăng nhập. | Xem sản phẩm, tìm kiếm, lọc danh mục. Không được thanh toán hay quản trị. |
| **Khách Hàng (Customer)** | Khách hàng đã có tài khoản định danh trong hệ thống. | Tạo đơn hàng, theo dõi lịch sử đơn, hủy đơn chờ xử lý, quản lý hồ sơ cá nhân. |
| **Nhân Viên Kho (Warehouse Staff)**| Nhân viên phụ trách xuất nhập kho và kiểm kê hàng hóa. | Thêm, sửa, xóa sản phẩm, cập nhật số lượng tồn kho, xem danh sách hàng sắp hết. |
| **Quản Lý Cấp Cao (Manager)** | Lãnh đạo hoặc giám đốc điều hành chuỗi TechNova. | Toàn quyền quản trị hệ thống, cấp quyền cho nhân viên, xem thống kê doanh thu. |

### 2.4 Môi trường vận hành (Operating Environment)
- **Nền tảng chạy**: Java Virtual Machine (JVM) OpenJDK 21 trở lên trên Windows Server / Linux Ubuntu 22.04 LTS / Docker Containers.
- **Hệ quản trị CSDL**: MySQL 8.0+ (hoặc H2 Database phục vụ môi trường kiểm thử độc lập).
- **Giao thức mạng**: HTTPS / TLS 1.3, cổng mặc định 8080 (REST API) và 3306 (MySQL).

### 2.5 Ràng buộc thiết kế và triển khai (Design & Implementation Constraints)
1. **Ngôn ngữ & Framework**: Bắt buộc sử dụng Java 21, Spring Boot 3.3.x, Spring Data JPA, Spring Security 6.
2. **Cơ chế xác thực**: Bắt buộc sử dụng Stateless JWT Authentication với thuật toán ký HMAC-SHA256 (khóa bí mật tối thiểu 256-bit).
3. **Xử lý hiệu năng**: Bắt buộc 100% quan hệ ORM dùng `FetchType.LAZY`, sử dụng `@EntityGraph` loại bỏ hoàn toàn lỗi N+1 Query.
4. **Chuẩn hóa phản hồi**: Tất cả response (kể cả 401 Unauthorized và 403 Forbidden) bắt buộc trả về định dạng JSON theo schema thống nhất, không dùng Whitelabel Error mặc định của Spring.

---

## PHẦN 3: YÊU CẦU GIAO DIỆN BÊN NGOÀI

### 3.1 Giao diện người dùng (User Interfaces)
Hệ thống Backend cung cấp tài liệu trực quan tương tác qua **Swagger UI (OpenAPI 3.0)** tại đường dẫn `http://localhost:8080/swagger-ui.html` cho phép kiểm thử trực tiếp các endpoint, kèm theo nút Authorization nhập JWT Bearer Token.

### 3.2 Giao diện phần mềm & Giao thức REST API (Software Interfaces)
Toàn bộ các yêu cầu HTTP đều sử dụng giao thức chuẩn RESTful với các phương thức: `GET` (Đọc dữ liệu), `POST` (Tạo mới), `PUT` (Cập nhật toàn phần), `DELETE` (Xóa tài nguyên).

### 3.3 Chuẩn định dạng trao đổi dữ liệu (Data Format & Status Codes)

#### Định Dạng Phản Hồi Thành Công (200 OK / 201 Created):
```json
{
  "success": true,
  "statusCode": 200,
  "message": "Thao tác thực hiện thành công!",
  "data": { ... },
  "timestamp": "2026-08-31T00:00:00.000+07:00"
}
```

#### Định Dạng Phản Hồi Thất Bại (400 / 401 / 403 / 404 / 500):
```json
{
  "success": false,
  "statusCode": 403,
  "message": "Access Denied: You do not have the required permissions to perform this operation.",
  "data": null,
  "timestamp": "2026-08-31T00:00:00.000+07:00"
}
```

---

## PHẦN 4: YÊU CẦU CHỨC NĂNG CHI TIẾT (FUNCTIONAL REQUIREMENTS)

### 4.1 Phân hệ Xác thực & Quản lý Tài khoản (Authentication)

#### `FR-01`: Đăng ký tài khoản mới
- **Tác nhân**: Khách vãng lai (`GUEST`).
- **Mô tả**: Cho phép người dùng đăng ký tài khoản khách hàng mới vào hệ thống.
- **Tiền điều kiện**: Chưa đăng nhập.
- **Dữ liệu đầu vào**: `username` (5-50 ký tự), `email` (đúng định dạng email), `password` (tối thiểu 6 ký tự), `fullName`, `phone`, `address`.
- **Luồng chính**:
  1. Người dùng gửi `POST /api/v1/auth/register` kèm thông tin đăng ký.
  2. Hệ thống kiểm tra tính duy nhất của `username` và `email`.
  3. Hệ thống băm mật khẩu bằng thuật toán **BCrypt** với độ phức tạp cao (`BCryptPasswordEncoder`).
  4. Hệ thống gán quyền mặc định `ROLE_CUSTOMER` và lưu người dùng vào bảng `users`.
  5. Trả về `201 Created` kèm thông điệp đăng ký thành công.
- **Luồng ngoại lệ**:
  - `username` hoặc `email` đã tồn tại -> Trả về `400 Bad Request` ("Tên đăng nhập hoặc Email đã được sử dụng!").
  - Dữ liệu thiếu hoặc sai quy cách -> Trả về `400 Bad Request` với danh sách lỗi chi tiết từ Validation.

#### `FR-02`: Đăng nhập & Cấp phát JWT Token
- **Tác nhân**: Tất cả người dùng (`GUEST`, `CUSTOMER`, `STAFF`, `MANAGER`).
- **Mô tả**: Xác thực thông tin tài khoản và trả về JWT Bearer Token.
- **Dữ liệu đầu vào**: `username` và `password`.
- **Luồng chính**:
  1. Người dùng gửi `POST /api/v1/auth/login`.
  2. Spring Security `AuthenticationManager` xác thực tài khoản và mật khẩu.
  3. Hệ thống kiểm tra trạng thái tài khoản (`active == true`).
  4. `JwtTokenProvider` tạo chuỗi JWT chứa `username`, danh sách các quyền (`roles`), thời điểm khởi tạo và thời hạn hết hạn (24 giờ).
  5. Trả về `200 OK` kèm chuỗi Access Token và thông tin User.
- **Luồng ngoại lệ**: Sai tài khoản hoặc mật khẩu -> Trả về `401 Unauthorized` dạng JSON.

---

### 4.2 Phân hệ Quản lý Danh mục & Sản phẩm (Product Catalog)

#### `FR-03`: Duyệt & Tìm kiếm sản phẩm công khai
- **Tác nhân**: Tất cả các vai trò.
- **Mô tả**: Xem danh sách sản phẩm với hỗ trợ phân trang (Pagination), tìm kiếm theo từ khóa (Keyword) và lọc theo danh mục (Category: `PHONE`, `LAPTOP`, `ACCESSORY`).
- **Endpoint**: `GET /api/v1/public/products` (Params: `page`, `size`, `keyword`, `category`, `sortBy`).

#### `FR-04`: Quản lý sản phẩm & Kho hàng (Admin Products)
- **Tác nhân**: Nhân viên kho (`ROLE_STAFF`) hoặc Quản lý (`ROLE_MANAGER`).
- **Mô tả**: Thêm mới, chỉnh sửa thông tin giá, thông số, cập nhật số lượng tồn kho hoặc xóa sản phẩm.
- **Endpoints**:
  - `POST /api/v1/admin/products`: Thêm mới thiết bị.
  - `PUT /api/v1/admin/products/{id}`: Sửa thông tin sản phẩm và cập nhật kho.
  - `DELETE /api/v1/admin/products/{id}`: Xóa hoặc vô hiệu hóa sản phẩm.
  - `GET /api/v1/admin/products/low-stock`: Lọc các mặt hàng có tồn kho `<= 5` sản phẩm để lên kế hoạch nhập hàng.

---

### 4.3 Phân hệ Đặt hàng & Vòng đời Đơn hàng (Ordering)

#### `FR-05`: Tạo đơn đặt hàng (Checkout & Atomic Inventory Deduction)
- **Tác nhân**: Khách hàng (`ROLE_CUSTOMER`).
- **Mô tả**: Khách hàng chọn danh sách các sản phẩm và số lượng mua, hệ thống tạo đơn hàng và tự động trừ số lượng tồn kho tương ứng.
- **Endpoint**: `POST /api/v1/orders`.
- **Dữ liệu đầu vào**: Danh sách các `OrderItemDTO` (`productId`, `quantity`), `shippingAddress`, `paymentMethod`.
- **Quy tắc nghiệp vụ quan trọng**:
  1. Thực thi trong một Transaction duy nhất (`@Transactional`).
  2. Kiểm tra tồn kho của từng sản phẩm: Nếu `stockQuantity < requestedQuantity` -> Lập tức ném `InsufficientStockException` và Rollback toàn bộ.
  3. Trừ kho: `product.stockQuantity -= requestedQuantity`.
  4. Lưu **Snapshot Price** (`price_at_purchase = product.price`): Đảm bảo đơn hàng ghi nhận chính xác giá tại thời điểm giao dịch, không bị thay đổi nếu sau này nhân viên đổi giá sản phẩm.
  5. Khởi tạo mã đơn hàng duy nhất (ví dụ: `TN-20260830-XXXX`).
  6. Trạng thái mặc định: `PENDING`.

#### `FR-06`: Hủy đơn hàng & Hoàn kho (Order Cancellation)
- **Tác nhân**: Khách hàng sở hữu đơn hoặc Quản lý (`ROLE_MANAGER`).
- **Mô tả**: Hủy một đơn hàng đang ở trạng thái `PENDING`.
- **Endpoint**: `PUT /api/v1/orders/{id}/cancel`.
- **Quy tắc nghiệp vụ**: Chuyển trạng thái sang `CANCELLED` và tự động cộng hoàn trả số lượng các mặt hàng trong đơn vào tồn kho (`product.stockQuantity += item.quantity`).

---

### 4.4 Phân hệ Quản trị Phân quyền & Thống kê Doanh thu (Manager Operations)

#### `FR-07`: Quản lý tài khoản & Cấp quyền RBAC
- **Tác nhân**: Quản lý cấp cao (`ROLE_MANAGER`).
- **Mô tả**: Quản lý danh sách toàn bộ người dùng, kích hoạt/khóa tài khoản, và gán vai trò (`ROLE_STAFF` hoặc `ROLE_MANAGER`) cho các nhân viên khác.
- **Endpoints**:
  - `GET /api/v1/admin/users`: Danh sách người dùng nạp kèm Roles qua `@EntityGraph`.
  - `PUT /api/v1/admin/users/{id}/roles`: Thay đổi danh sách vai trò của một tài khoản.
  - `PUT /api/v1/admin/users/{id}/status`: Khóa hoặc mở khóa tài khoản.

#### `FR-08`: Thống kê & Phân tích Doanh thu
- **Tác nhân**: Quản lý cấp cao (`ROLE_MANAGER`).
- **Mô tả**: Xem tổng doanh thu lũy kế, tổng số đơn hàng theo trạng thái, doanh thu theo từng tháng và Top 5 sản phẩm bán chạy nhất.
- **Endpoints**:
  - `GET /api/v1/admin/analytics/revenue`: Tổng quan doanh thu hệ thống.
  - `GET /api/v1/admin/analytics/top-products`: Danh sách sản phẩm có doanh số cao nhất.

---

## PHẦN 5: YÊU CẦU PHI CHỨC NĂNG (NON-FUNCTIONAL REQUIREMENTS)

### 5.1 Hiệu năng & Giải quyết triệt để N+1 Query (`NFR-01`)
- **Vấn đề cần giải quyết**: Khi truy vấn đơn hàng hoặc người dùng, nếu không cấu hình tối ưu, Hibernate sẽ thực hiện 1 câu query lấy danh sách cha và N câu query con để lấy từng chi tiết item/role, làm tăng tải $N$ lần lên Database.
- **Giải pháp kỹ thuật bắt buộc**:
  1. Tất cả các quan hệ `@ManyToOne`, `@OneToMany`, `@ManyToMany` trong toàn bộ các Entity phải đặt `fetch = FetchType.LAZY`.
  2. Bắt buộc sử dụng `@EntityGraph` trong các truy vấn Repository để ép Hibernate sinh câu lệnh `LEFT OUTER JOIN` gom toàn bộ dữ liệu chỉ trong **1 câu SQL duy nhất**:
     - `UserRepository.findByUsernameWithRoles`: Join fetch bảng `roles`.
     - `OrderRepository.findByIdWithDetails`: Join fetch bảng `users`, `order_items`, `products`.
- **Chỉ tiêu hiệu năng**: Thời gian phản hồi (Response Time) trung bình của các API đọc dữ liệu đạt dưới `50ms` dưới điều kiện 1.000 requests/giây.

### 5.2 Bảo mật & Phân quyền RBAC (`NFR-02`)
1. **Stateless Security**: Không lưu Session state trên Server RAM, giảm tải tối đa cho máy chủ.
2. **Khóa ký JWT**: Sử dụng Secret Key có độ dài tối thiểu 256-bit chuẩn HMAC-SHA256, thời hạn sống 24h.
3. **Mã hóa mật khẩu**: 100% mật khẩu được băm một chiều bằng **BCrypt** (10 salt rounds).
4. **Bắt lỗi bảo mật ra JSON**:
   - Chưa đăng nhập (401) -> Bắt qua `CustomAuthenticationEntryPoint`.
   - Sai quyền truy cập (403) -> Bắt qua `CustomAccessDeniedHandler`.
   - Tuyệt đối không làm lộ Stack Trace hoặc thông tin nhạy cảm của Server ra bên ngoài.

### 5.3 Độ tin cậy & Tính toàn vẹn Transaction (`NFR-03`)
- Mọi quy trình liên quan đến biến động tồn kho và tài chính (Tạo đơn, Hủy đơn) phải được bao bọc trong transaction với mức độ cô lập dữ liệu chuẩn (`READ_COMMITTED`) và rollback ngay lập tức nếu xảy ra lỗi ngoại lệ (`rollbackFor = Exception.class`).

### 5.4 Khả năng mở rộng (`NFR-04`)
- Hệ thống hỗ trợ thiết lập Connection Pool tối ưu thông qua **HikariCP** với `maximum-pool-size = 20`, `minimum-idle = 5`, `connection-timeout = 30000ms`.
- Đánh chỉ mục (Index) trên các cột thường xuyên tìm kiếm và Join: `users.username`, `users.email`, `products.category`, `orders.order_number`, `orders.user_id`, `orders.created_at`.

---

## PHẦN 6: SƠ ĐỒ MÔ HÌNH HÓA KIẾN TRÚC

### 6.1 Sơ Đồ Use Case Tổng Quan

```mermaid
flowchart LR
    subgraph Actors ["Tác Nhân Hệ Thống (Actors)"]
        Guest["👤 Khách Vãng Lai (Guest)"]
        Customer["🛒 Khách Hàng (Customer)"]
        Staff["📦 Nhân Viên Kho (Warehouse Staff)"]
        Manager["👔 Quản Lý Cấp Cao (Manager)"]
    end

    subgraph Boundary ["Hệ Thống Backend TechNova Smart E-Shop"]
        UC01(["UC01: Đăng ký tài khoản"])
        UC02(["UC02: Đăng nhập & Nhận JWT Token"])
        UC03(["UC03: Xem danh mục & Tìm kiếm sản phẩm"])
        UC04(["UC04: Thêm vào giỏ & Đặt hàng (Checkout)"])
        UC05(["UC05: Xem lịch sử & Chi tiết đơn hàng"])
        UC06(["UC06: Hủy đơn hàng đang chờ"])
        
        UC07(["UC07: Quản lý sản phẩm (Thêm/Sửa/Xóa/Kho)"])
        UC08(["UC08: Cảnh báo hàng sắp hết"])
        
        UC09(["UC09: Quản lý người dùng & Cấp quyền RBAC"])
        UC10(["UC10: Xem báo cáo thống kê doanh thu"])
        
        UC_CheckStock(["<<include>> Kiểm tra tồn kho & Trừ kho"])
        UC_VerifyJWT(["<<include>> Xác thực JWT Token & Quyền"])
    end

    Guest --> UC01
    Guest --> UC02
    Guest --> UC03

    Customer --> UC02
    Customer --> UC03
    Customer --> UC04
    Customer --> UC05
    Customer --> UC06

    Staff --> UC02
    Staff --> UC07
    Staff --> UC08

    Manager --> UC02
    Manager --> UC07
    Manager --> UC09
    Manager --> UC10

    UC04 -.->|include| UC_CheckStock
    UC04 -.->|include| UC_VerifyJWT
    UC05 -.->|include| UC_VerifyJWT
    UC07 -.->|include| UC_VerifyJWT
    UC09 -.->|include| UC_VerifyJWT
    UC10 -.->|include| UC_VerifyJWT
    UC06 -.->|extend| UC05
```

---

### 6.2 Sơ Đồ Thực Thể Liên Kết Cơ Sở Dữ Liệu (ERD 3NF)

```mermaid
erDiagram
    USERS ||--o{ USER_ROLES : "has"
    ROLES ||--o{ USER_ROLES : "assigned_to"
    USERS ||--o{ ORDERS : "places"
    ORDERS ||--|{ ORDER_ITEMS : "contains"
    PRODUCTS ||--o{ ORDER_ITEMS : "ordered_in"

    USERS {
        BIGINT id PK "Khóa chính tự tăng"
        VARCHAR(50) username UK "Tên đăng nhập (Unique, Index)"
        VARCHAR(100) email UK "Email liên hệ (Unique, Index)"
        VARCHAR(255) password "Mật khẩu mã hóa BCrypt"
        VARCHAR(100) full_name "Họ và tên người dùng"
        VARCHAR(20) phone "Số điện thoại"
        VARCHAR(255) address "Địa chỉ giao hàng mặc định"
        BOOLEAN active "Trạng thái hoạt động (1=Active, 0=Locked)"
        DATETIME created_at "Thời điểm tạo tài khoản"
        DATETIME updated_at "Thời điểm cập nhật gần nhất"
    }

    ROLES {
        BIGINT id PK "Khóa chính tự tăng"
        VARCHAR(50) name UK "Tên vai trò: ROLE_CUSTOMER, ROLE_STAFF, ROLE_MANAGER"
        VARCHAR(255) description "Mô tả trách nhiệm của vai trò"
    }

    USER_ROLES {
        BIGINT user_id PK,FK "Mã người dùng (users.id)"
        BIGINT role_id PK,FK "Mã vai trò (roles.id)"
    }

    PRODUCTS {
        BIGINT id PK "Khóa chính tự tăng"
        VARCHAR(150) name "Tên thiết bị điện tử (Index)"
        TEXT description "Mô tả thông số kỹ thuật chi tiết"
        DECIMAL(12,2) price "Giá niêm yết hiện tại (NOT NULL, > 0)"
        INT stock_quantity "Số lượng tồn trong kho (NOT NULL, >= 0)"
        VARCHAR(50) category "Danh mục: PHONE, LAPTOP, ACCESSORY (Index)"
        VARCHAR(255) image_url "Đường dẫn hình ảnh sản phẩm"
        BOOLEAN active "Trạng thái kinh doanh (1=Đang bán, 0=Ngừng bán)"
        DATETIME created_at "Thời điểm tạo sản phẩm"
        DATETIME updated_at "Thời điểm cập nhật"
    }

    ORDERS {
        BIGINT id PK "Khóa chính tự tăng"
        VARCHAR(50) order_number UK "Mã đơn hàng độc nhất (Index, VD: TN-20260830-001)"
        BIGINT user_id FK "Người đặt mua (users.id, Index)"
        DECIMAL(14,2) total_amount "Tổng giá trị đơn hàng (NOT NULL)"
        VARCHAR(30) status "Trạng thái: PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED"
        VARCHAR(255) shipping_address "Địa chỉ giao nhận thực tế"
        VARCHAR(50) payment_method "Phương thức: COD, BANK_TRANSFER, VNPAY"
        DATETIME created_at "Thời điểm đặt hàng (Index)"
        DATETIME updated_at "Thời điểm cập nhật trạng thái"
    }

    ORDER_ITEMS {
        BIGINT id PK "Khóa chính tự tăng"
        BIGINT order_id FK "Mã đơn hàng liên kết (orders.id, Index)"
        BIGINT product_id FK "Mã sản phẩm (products.id, Index)"
        INT quantity "Số lượng mua (NOT NULL, > 0)"
        DECIMAL(12,2) price_at_purchase "Giá sản phẩm tại thời điểm mua (Snapshot Price)"
        DECIMAL(14,2) subtotal "Thành tiền = quantity * price_at_purchase"
    }
```

---

### 6.3 Sơ Đồ Tuần Tự Xác Thực JWT & Phân Quyền RBAC

```mermaid
sequenceDiagram
    autonumber
    actor Client as 🌐 Client (Postman / Frontend)
    participant Filter as 🛡️ JwtAuthenticationFilter
    participant Provider as 🔑 JwtTokenProvider
    participant SecCtx as 🔒 SecurityContextHolder
    participant EntryPoint as ⚠️ CustomAuthenticationEntryPoint (401)
    participant AccessDenied as ⛔ CustomAccessDeniedHandler (403)
    participant Controller as ⚙️ Spring REST Controller

    Note over Client,Controller: KỊCH BẢN 1: GỌI API KHÔNG CÓ TOKEN HOẶC TOKEN HẾT HẠN (401)
    Client->>Filter: GET /api/v1/orders (No Token / Expired JWT)
    Filter->>Provider: validateToken(jwt) -> Ném JwtException / False
    Filter->>SecCtx: Không set Authentication
    Filter->>EntryPoint: commence(request, response, authException)
    EntryPoint-->>Client: 401 Unauthorized JSON {"success": false, "statusCode": 401, "message": "Token không hợp lệ hoặc đã hết hạn!"}

    Note over Client,Controller: KỊCH BẢN 2: CUSTOMER CỐ TÌNH TRUY CẬP API QUẢN TRỊ ADMIN (403)
    Client->>Filter: GET /api/v1/admin/users (Bearer Token có ROLE_CUSTOMER)
    Filter->>Provider: validateToken(jwt) -> Hợp lệ
    Provider-->>Filter: Username="customer1", Authorities=["ROLE_CUSTOMER"]
    Filter->>SecCtx: setAuthentication(UsernamePasswordAuthenticationToken)
    Filter->>Controller: Chuyển tiếp Request tới Endpoint
    Note over Controller: Spring Security kiểm tra hasRole('MANAGER') -> Thất bại!
    Controller->>AccessDenied: handle(request, response, accessDeniedException)
    AccessDenied-->>Client: 403 Forbidden JSON {"success": false, "statusCode": 403, "message": "Bạn không có quyền truy cập tài nguyên này!"}

    Note over Client,Controller: KỊCH BẢN 3: MANAGER TRUY CẬP ĐÚNG QUYỀN (200 OK)
    Client->>Filter: GET /api/v1/admin/users (Bearer Token có ROLE_MANAGER)
    Filter->>Provider: validateToken(jwt) -> Hợp lệ (ROLE_MANAGER)
    Filter->>SecCtx: setAuthentication(...)
    Filter->>Controller: hasRole('MANAGER') -> HỢP LỆ
    Controller-->>Client: 200 OK JSON {"success": true, "statusCode": 200, "data": [...]}
```

---

### 6.4 Sơ Đồ Tuần Tự Tối Ưu Hóa Truy Vấn Bằng JPA `@EntityGraph`

```mermaid
sequenceDiagram
    autonumber
    actor Client as 🌐 Client
    participant Service as 💼 OrderService
    participant Repo as 🗄️ OrderRepository
    participant DB as 🐬 MySQL Database

    Note over Client,DB: THỰC THI CHUẨN VỚI @EntityGraph (1 SINGLE QUERY - 0 PHÁT SINH N+1)
    Client->>Service: GET /api/v1/orders/1 (Lấy chi tiết đơn hàng)
    Service->>Repo: findByIdWithDetails(1L)
    Note over Repo: @EntityGraph(attributePaths = {"user", "orderItems", "orderItems.product"})
    Repo->>DB: SELECT o.*, u.*, oi.*, p.* FROM orders o LEFT JOIN users u ON o.user_id = u.id LEFT JOIN order_items oi ON o.id = oi.order_id LEFT JOIN products p ON oi.product_id = p.id WHERE o.id = 1
    DB-->>Repo: 1 Row Set (Chứa toàn bộ dữ liệu Orders, Users, Items, Products)
    Repo-->>Service: Trả về Order Entity (Toàn bộ collections đã được eagerly initialized)
    Service->>Service: Map sang OrderResponseDTO (Không kích hoạt Lazy queries phụ)
    Service-->>Client: 200 OK (Latency cực thấp ~5ms)
```
