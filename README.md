# TicketHub

Hệ thống bán vé sự kiện trực tuyến (dự án cá nhân), lấy cảm hứng từ các nền tảng bán vé thực tế.

## Công nghệ

- Java 25, Spring Boot 4
- PostgreSQL 16, Flyway
- Spring Security, JWT (OAuth2 Resource Server)
- Swagger / OpenAPI (springdoc)
- Docker Compose

## Cách chạy

1. Chạy database: `docker compose up -d` (PostgreSQL chạy ở cổng `5433` trên máy)
2. Chạy ứng dụng: `./mvnw spring-boot:run` (Windows: `.\mvnw.cmd spring-boot:run`)
3. Ứng dụng chạy tại http://localhost:8080
4. Thử API trên Swagger: http://localhost:8080/swagger-ui.html

### Tạo admin đầu tiên

Chưa có admin nào để gọi API đổi vai trò, nên admin đầu tiên phải tạo trực tiếp trong database:

```
docker exec -it tickethub-db psql -U tickethub -d tickethub -c "UPDATE users SET role = 'ADMIN' WHERE email = 'email-cua-ban@gmail.com'"
```

Sau đó đăng nhập lại để lấy token mới (token cũ vẫn mang vai trò cũ).

## Tiến độ

### Bước 0: Khởi tạo project ✅

- [x] Tạo project Spring Boot, chạy PostgreSQL bằng Docker Compose
- [x] Kết nối database, Flyway migration đầu tiên (`V1__init.sql`)
- [x] Viết README, đưa code lên GitHub

### Bước 1: Module người dùng (xác thực và phân quyền)

- [x] **1.1** Thêm thư viện JWT, Swagger; tạo bảng `users` (`V2__create_users.sql`)
- [x] **1.2** Entity `User`, enum `Role`, `UserRepository`
- [x] **1.3** Cấu hình Spring Security + JWT (`SecurityConfig`, `JwtService`)
- [x] **1.4** API đăng ký `POST /api/auth/register`
- [x] **1.5** API đăng nhập `POST /api/auth/login`, trả về JWT
- [x] **1.6** Xử lý lỗi chung, trả lỗi dạng JSON thống nhất (`ApiException`, `GlobalExceptionHandler`)
- [x] **1.7** Phân quyền theo vai trò, API `GET /api/me` và API đổi vai trò cho admin
- [ ] **1.8** Hoàn thiện Swagger, thử toàn bộ API

## Danh sách API

| Phương thức | Đường dẫn | Quyền | Mô tả |
|---|---|---|---|
| `POST` | `/api/auth/register` | Ai cũng gọi được | Đăng ký tài khoản (mặc định là `CUSTOMER`) |
| `POST` | `/api/auth/login` | Ai cũng gọi được | Đăng nhập, trả về `accessToken` (JWT, hạn 1 giờ) |
| `GET` | `/api/me` | Đã đăng nhập | Xem thông tin của chính mình |
| `PATCH` | `/api/admin/users/{id}/role` | `ADMIN` | Đổi vai trò của người dùng khác |

Các API cần đăng nhập phải gửi kèm header `Authorization: Bearer <accessToken>`.

### Mã lỗi

| HTTP | `code` | Khi nào |
|---|---|---|
| 400 | `VALIDATION_FAILED` | Dữ liệu gửi lên sai định dạng (kèm `errors` cho từng trường) |
| 400 | `CANNOT_CHANGE_OWN_ROLE` | Admin tự đổi vai trò của chính mình |
| 401 | `INVALID_CREDENTIALS` | Sai email hoặc mật khẩu |
| 401 | | Không có token, token sai hoặc hết hạn |
| 403 | `FORBIDDEN` | Không đủ quyền |
| 404 | `USER_NOT_FOUND` | Không tìm thấy người dùng |
| 409 | `EMAIL_ALREADY_USED` | Email đã được đăng ký |

## Cấu trúc thư mục

```
src/main/java/com/tickethub/tickethub/
├── TickethubApplication.java      # Điểm khởi động
├── shared/
│   ├── config/                    # SecurityConfig, OpenApiConfig
│   └── error/                     # ApiException, GlobalExceptionHandler
└── user/
    ├── domain/                    # User, Role
    ├── application/               # AuthService, UserService, JwtService
    ├── infrastructure/            # UserRepository
    └── web/                       # Controller và DTO (request/response)

src/main/resources/
├── application.yml
└── db/migration/                  # V1__init.sql, V2__create_users.sql
```

## Luồng khởi động

```
1. Maven đọc pom.xml → tải thư viện (nếu chưa có) → biên dịch code Java
2. Chạy hàm main()
   ├─ Đổi múi giờ sang Asia/Ho_Chi_Minh
   └─ Khởi động Spring Boot
3. Spring Boot đọc application.yml → biết database ở localhost:5433
4. Kết nối vào PostgreSQL trong container Docker
5. Flyway kiểm tra db/migration → chạy các file migration mới
6. Hibernate kiểm tra (validate) các bảng
7. Bật Spring Security (kiểm tra JWT ở mỗi request)
8. Tomcat mở cổng 8080 → "Started TickethubApplication"
```
