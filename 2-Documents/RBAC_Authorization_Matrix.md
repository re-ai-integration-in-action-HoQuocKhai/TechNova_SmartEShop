# MA TRẬN PHÂN QUYỀN TRUY CẬP (RBAC AUTHORIZATION MATRIX)
## HỆ THỐNG SMART E-SHOP - CÔNG TY TECHNOVA

---

## 1. Định Nghĩa Các Vai Trò (Roles)

| Tên Vai Trò (Role Name) | Mã Hệ Thống | Mô Tả Trách Nhiệm & Giới Hạn Quyền Hạn |
| :--- | :--- | :--- |
| **Khách Vãng Lai** | `GUEST` (Anonymous) | Người dùng chưa đăng ký hoặc chưa đăng nhập. Chỉ được xem danh mục sản phẩm, tìm kiếm thông tin thiết bị điện tử. Không thể thanh toán hoặc truy cập các chức năng quản trị. |
| **Khách Hàng** | `ROLE_CUSTOMER` | Người dùng đã đăng ký tài khoản và đăng nhập thành công. Được tạo đơn hàng, quản lý đơn cá nhân, xem và cập nhật hồ sơ cá nhân. Tuyệt đối không có quyền vào khu vực Admin. |
| **Nhân Viên Kho** | `ROLE_STAFF` | Nhân viên quản lý kho hàng TechNova. Có quyền thêm mới thiết bị, chỉnh sửa thông tin, giá, số lượng tồn kho, xóa sản phẩm và theo dõi các sản phẩm sắp hết hàng. |
| **Quản Lý Cấp Cao** | `ROLE_MANAGER` | Người quản lý có toàn quyền trên hệ thống: xem dashboard doanh thu theo thời gian thực, cấp quyền/thu hồi quyền cho nhân viên khác, quản lý tài khoản người dùng và quản lý sản phẩm. |

---

## 2. Ma Trận Phân Quyền Chi Tiết Theo REST Endpoints

| STT | HTTP Method | Endpoint URI | GUEST | ROLE_CUSTOMER | ROLE_STAFF | ROLE_MANAGER | Ghi Chú Nghiệp Vụ & Ràng Buộc |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **1** | `POST` | `/api/v1/auth/register` | ✅ | ❌ | ❌ | ❌ | Đăng ký tài khoản mới (Mặc định gắn `ROLE_CUSTOMER`) |
| **2** | `POST` | `/api/v1/auth/login` | ✅ | ✅ | ✅ | ✅ | Đăng nhập hệ thống, trả về Bearer JWT Token |
| **3** | `GET` | `/api/v1/public/products` | ✅ | ✅ | ✅ | ✅ | Xem danh sách sản phẩm phân trang & lọc danh mục |
| **4** | `GET` | `/api/v1/public/products/{id}` | ✅ | ✅ | ✅ | ✅ | Xem chi tiết thông số kỹ thuật sản phẩm |
| **5** | `GET` | `/api/v1/public/products/categories` | ✅ | ✅ | ✅ | ✅ | Lấy danh mục sản phẩm (PHONE, LAPTOP, ACCESSORY) |
| **6** | `GET` | `/api/v1/user/profile` | ❌ | ✅ | ✅ | ✅ | Xem thông tin hồ sơ tài khoản hiện tại |
| **7** | `PUT` | `/api/v1/user/profile` | ❌ | ✅ | ✅ | ✅ | Cập nhật số điện thoại, địa chỉ giao hàng cá nhân |
| **8** | `POST` | `/api/v1/orders` | ❌ | ✅ | ❌ | ❌ | Đặt hàng (Checkout): Trừ kho tự động, lưu snapshot price |
| **9** | `GET` | `/api/v1/orders/my-orders` | ❌ | ✅ | ❌ | ❌ | Xem danh sách đơn hàng đã mua của chính mình |
| **10** | `GET` | `/api/v1/orders/{id}` | ❌ | ✅ | ❌ | ✅ | Xem chi tiết đơn hàng (Chủ đơn hoặc Manager) |
| **11** | `PUT` | `/api/v1/orders/{id}/cancel` | ❌ | ✅ | ❌ | ✅ | Hủy đơn đang ở trạng thái PENDING và hoàn kho |
| **12** | `POST` | `/api/v1/admin/products` | ❌ | ❌ | ✅ | ✅ | Thêm mới thiết bị điện tử vào kho |
| **13** | `PUT` | `/api/v1/admin/products/{id}` | ❌ | ❌ | ✅ | ✅ | Cập nhật giá, số lượng tồn kho, mô tả sản phẩm |
| **14** | `DELETE` | `/api/v1/admin/products/{id}` | ❌ | ❌ | ✅ | ✅ | Xóa (hoặc ngừng kinh doanh) sản phẩm |
| **15** | `GET` | `/api/v1/admin/products/low-stock` | ❌ | ❌ | ✅ | ✅ | Quét danh sách các sản phẩm có tồn kho <= 5 cái |
| **16** | `GET` | `/api/v1/admin/users` | ❌ | ❌ | ❌ | ✅ | Xem toàn bộ danh sách tài khoản và phân quyền |
| **17** | `PUT` | `/api/v1/admin/users/{id}/roles` | ❌ | ❌ | ❌ | ✅ | Cấp quyền hoặc đổi vai trò (STAFF / MANAGER) |
| **18** | `PUT` | `/api/v1/admin/users/{id}/status` | ❌ | ❌ | ❌ | ✅ | Khóa / Kích hoạt tài khoản người dùng |
| **19** | `GET` | `/api/v1/admin/analytics/revenue` | ❌ | ❌ | ❌ | ✅ | Thống kê tổng doanh thu và doanh thu theo tháng |
| **20** | `GET` | `/api/v1/admin/analytics/top-products`| ❌ | ❌ | ❌ | ✅ | Xem top các sản phẩm bán chạy nhất |

---

## 3. Quy Tắc Xử Lý Vi Phạm Quyền Truy Cập (Security Violations)

1. **Truy cập không hợp lệ khi chưa đăng nhập (Thiếu Token hoặc Token hết hạn)**:
   - Hệ thống chặn ngay tại `JwtAuthenticationFilter`.
   - `CustomAuthenticationEntryPoint` trả về mã lỗi `401 Unauthorized` dạng JSON:
     ```json
     {
       "success": false,
       "statusCode": 401,
       "message": "Full authentication is required to access this resource. Please provide a valid Bearer Token.",
       "timestamp": "2026-08-31T00:00:00.000+07:00"
     }
     ```
2. **Truy cập trái quyền (Ví dụ: Khách hàng truy cập `/api/v1/admin/**` hoặc Nhân viên kho truy cập `/api/v1/admin/users`)**:
   - Hệ thống chặn tại `AuthorizationFilter` của Spring Security.
   - `CustomAccessDeniedHandler` trả về mã lỗi `403 Forbidden` dạng JSON:
     ```json
     {
       "success": false,
       "statusCode": 403,
       "message": "Access Denied: You do not have the required permissions (ROLE_MANAGER/ROLE_STAFF) to perform this operation.",
       "timestamp": "2026-08-31T00:00:00.000+07:00"
     }
     ```
