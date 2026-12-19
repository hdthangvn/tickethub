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
