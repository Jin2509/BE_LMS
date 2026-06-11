# Hướng Dẫn Cài Đặt Backend Hệ Thống LMS

## Thông Tin Phiên Bản Sử Dụng

| Công nghệ | Phiên bản | Ghi chú |
|-----------|-----------|---------|
| Java | 25 | JDK 25 (tương thích với Spring Boot 3.x) |
| Spring Boot | 3.5.15 | Framework chính |
| Maven | 3.x (tương thích) | Công cụ build |
| SQL Server | 2019 trở lên | Cơ sở dữ liệu |
| JJWT | 0.12.6 | Tạo và xác thực JWT token |
| Lombok | 1.18.42 | Giảm boilerplate code |
| ModelMapper | 3.2.1 | Map DTO ↔ Entity |
| SpringDoc OpenAPI | 2.8.8 | Tạo tài liệu API (Swagger UI) |

## Yêu Cầu Hệ Thống

- JDK 25 hoặc mới hơn
- Maven 3.6+
- SQL Server 2019+ (hoặc Azure SQL)
- IDE: IntelliJ IDEA / Eclipse / VS Code (có extension Spring Boot)

## Bước 1: Cài Đặt Môi Trường

1. Tải và cài đặt **JDK 25** từ [Oracle](https://www.oracle.com/java/technologies/downloads/) hoặc [OpenJDK](https://adoptium.net/).
2. Cài đặt **Maven** (hoặc dùng Maven Wrapper đi kèm project).
3. Cài đặt **SQL Server** và tạo một database mới (ví dụ: `HT_LMS`).

## Bước 2: Cấu Hình Cơ Sở Dữ Liệu

Mở file `src/main/resources/application-dev.yml` và chỉnh sửa các thông số sau:

```yaml
spring:
  datasource:
    url: jdbc:sqlserver://localhost:1433;databaseName=HT_LMS;encrypt=false;trustServerCertificate=true
    username: sa  # Thay bằng username SQL Server của bạn
    password: your_password  # Thay bằng mật khẩu của bạn
```

**Lưu ý**: 
- Đảm bảo SQL Server đã bật chế độ TCP/IP và cổng 1433.
- Đảm bảo tài khoản có quyền tạo bảng (vì `ddl-auto: update` sẽ tự động tạo bảng khi chạy lần đầu).

## Bước 3: Cấu Hình JWT Secret Key

Trong cùng file `application-dev.yml`, thay đổi `jwt.secret` thành một khóa bí mật an toàn (ít nhất 256 bit cho thuật toán HS256):

```yaml
jwt:
  secret: your-secret-key-must-be-at-least-256-bits-long-for-hs256-algorithm-change-this-in-production
  expiration: 86400000  # 24 giờ (ms)
  refresh-expiration: 604800000  # 7 ngày (ms)
```

## Bước 4: Chạy Ứng Dụng

### Cách 1: Dùng Maven Wrapper (không cần cài Maven toàn cục)
Trên macOS/Linux:
```bash
./mvnw spring-boot:run
```
Trên Windows:
```cmd
mvnw.cmd spring-boot:run
```

### Cách 2: Dùng IDE
- Mở project bằng IntelliJ IDEA / Eclipse.
- Đợi IDE tải dependencies.
- Chạy file `LmsBeApplication.java` (class có `main` method).

## Bước 5: Kiểm Tra Ứng Dụng

Sau khi chạy thành công:
- Ứng dụng sẽ chạy trên `http://localhost:8080` (mặc định).
- Mở trình duyệt và truy cập Swagger UI để xem tài liệu API: `http://localhost:8080/swagger-ui/index.html`.

## Cấu Hình Môi Trường Production (Nếu Cần)

File `application-prod.yml` dành cho môi trường production. Chỉnh sửa các thông số tương tự, nhưng nhớ:
- Đổi `ddl-auto: validate` (không tự động thay đổi schema).
- Sử dụng secret key an toàn, không lưu trực tiếp vào file (sử dụng biến môi trường).
- Bật encrypt SSL cho kết nối SQL Server.

## CORS Configuration

Trong file `CorsConfig.java`, bạn có thể thêm các origin cho phép:
```java
config.setAllowedOrigins(Arrays.asList("http://localhost:3000", "http://your-domain.com"));
```
