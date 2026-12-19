# TicketHub

Hệ thống bán vé sự kiện trực tuyến (dự án cá nhân), lấy cảm hứng từ các nền tảng bán vé thực tế.

## Công nghệ

- Java 25, Spring Boot 4
- PostgreSQL 16, Flyway
- Spring Security
- Docker Compose

## Cách chạy

1. Chạy database: `docker compose up -d` (PostgreSQL chạy ở cổng `5433` trên máy)
2. Chạy ứng dụng: `./mvnw spring-boot:run` (Windows: `.\mvnw.cmd spring-boot:run`)
3. Ứng dụng chạy tại http://localhost:8080

## Luồng

1. Maven đọc pom.xml → tải thư viện (nếu chưa có) → biên dịch code Java
2. Chạy hàm main()
   ├─ Đổi múi giờ sang Asia/Ho_Chi_Minh
   └─ Khởi động Spring Boot
3. Spring Boot đọc application.yml → biết database ở localhost:5433
4. Kết nối vào PostgreSQL trong container Docker
5. Flyway kiểm tra db/migration → chạy V1\_\_init.sql
6. Hibernate kiểm tra (validate) các bảng
7. Bật Spring Security
8. Tomcat mở cổng 8080 → "Started TickethubApplication"
9. Bạn mở trình duyệt vào localhost:8080 → gặp bảo vệ (trang đăng nhập)
