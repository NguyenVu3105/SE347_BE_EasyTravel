# EasyTravel Backend

## 1. Giới thiệu
EasyTravel Backend là hệ thống cung cấp REST API cho ứng dụng frontend EasyTravel. Dự án này hỗ trợ các tính năng chính như:
- Quản lý tài khoản người dùng
- Đặt phòng khách sạn và tour du lịch
- Quản lý bình luận, đánh giá
- Xử lý thanh toán
- Quản lý thông báo

## 2. Tech stack
Dự án sử dụng các công nghệ sau:
- **Java 17**: Ngôn ngữ lập trình chính
- **Spring Boot**: Framework chính để xây dựng ứng dụng
- **Spring Security**: Xác thực và phân quyền
- **JWT (JSON Web Token)**: Quản lý phiên đăng nhập
- **Hibernate**: ORM để làm việc với cơ sở dữ liệu
- **MySQL**: Cơ sở dữ liệu chính
- **Maven**: Quản lý dependencies
- **AWS SDK**: Tích hợp với dịch vụ S3

## 3. Cách chạy dự án

### Bước 1: Clone repository
```bash
git clone <repository-url>
```

### Bước 2: Cấu hình môi trường
Tạo file `.env` trong thư mục gốc dự án và cấu hình các biến môi trường cần thiết (xem mục [Environment Variables](#4-environment-variables-env)).

### Bước 3: Chạy ứng dụng
```bash
mvn spring-boot:run
```

### Bước 4: Kiểm tra server
Mở trình duyệt và truy cập: `http://localhost:8080`

## 4. Environment Variables (.env)
Dự án sử dụng các biến môi trường sau:

| Biến                 | Mô tả                                   | Bắt buộc |
|----------------------|-----------------------------------------|----------|
| `DB_HOST`           | Địa chỉ host của cơ sở dữ liệu          | Có       |
| `DB_PORT`           | Cổng kết nối cơ sở dữ liệu              | Có       |
| `DB_NAME`           | Tên cơ sở dữ liệu                      | Có       |
| `DB_USER`           | Tên người dùng cơ sở dữ liệu           | Có       |
| `DB_PASSWORD`       | Mật khẩu cơ sở dữ liệu                 | Có       |
| `JWT_SECRET`        | Secret key để ký JWT                   | Có       |
| `JWT_EXPIRATION`    | Thời gian hết hạn của JWT (ms)         | Có       |
| `AWS_ACCESS_KEY`    | Access key cho AWS                     | Có       |
| `AWS_SECRET_KEY`    | Secret key cho AWS                     | Có       |
| `AWS_S3_REGION`     | Region của dịch vụ S3                  | Có       |
| `AWS_S3_BUCKETNAME` | Tên bucket S3                          | Có       |
| `VNPAY_PAY_URL`     | URL thanh toán VNPay                   | Có       |
| `VNPAY_RETURN_URL`  | URL trả về sau thanh toán VNPay        | Có       |
| `VNPAY_TMN_CODE`    | Mã terminal VNPay                      | Có       |
| `VNPAY_SECRET_KEY`  | Secret key VNPay                       | Có       |
| `VNPAY_VERSION`     | Phiên bản API VNPay                    | Có       |
| `VNPAY_COMMAND`     | Command API VNPay                      | Có       |
| `VNPAY_ORDER_TYPE`  | Loại đơn hàng VNPay                    | Có       |
| `VNPAY_API_URL`     | URL API VNPay                          | Có       |
| `APP_FRONTEND_URL`  | URL của frontend                       | Không    |

### File `.env`
```env
DB_HOST=localhost
DB_PORT=3306
DB_NAME=easytravel
DB_USER=root
DB_PASSWORD=yourpassword
JWT_SECRET=your_jwt_secret
JWT_EXPIRATION=86400000
AWS_ACCESS_KEY=your_aws_access_key
AWS_SECRET_KEY=your_aws_secret_key
AWS_S3_REGION=us-east-1
AWS_S3_BUCKETNAME=your_bucket_name
VNPAY_PAY_URL=https://sandbox.vnpayment.vn/paymentv2/vpcpay.html
VNPAY_RETURN_URL=http://localhost:8080/payment/vn-pay-callback
VNPAY_TMN_CODE=your_tmn_code
VNPAY_SECRET_KEY=your_vnpay_secret_key
VNPAY_VERSION=2.1.0
VNPAY_COMMAND=pay
VNPAY_ORDER_TYPE=topup
VNPAY_API_URL=https://sandbox.vnpayment.vn/gateway/api
APP_FRONTEND_URL=http://localhost:5173
```

## 5. Cấu trúc thư mục
```
SE347_BE_EasyTravel/
├── src/
│   ├── main/
│   │   ├── java/SE347/EasyTravel/
│   │   │   ├── controller/    # Các controller xử lý request
│   │   │   ├── dao/           # Các repository làm việc với DB
│   │   │   ├── dto/           # Các lớp DTO (Data Transfer Object)
│   │   │   ├── entity/        # Các entity ánh xạ với bảng DB
│   │   │   ├── service/       # Các service xử lý logic
│   │   │   ├── utils/         # Các tiện ích chung
│   ├── resources/             # File cấu hình ứng dụng
├── test/                      # Các file test
```

## 6. Scripts
Dự án sử dụng Maven để quản lý các script. Các lệnh phổ biến:
- `./mvnw spring-boot:run`: Chạy ứng dụng ở chế độ phát triển
- `./mvnw clean package`: Build ứng dụng thành file JAR

## 7. API Overview
### Account APIs
- **`POST /api/auth/login`**: Đăng nhập
- **`POST /api/auth/register`**: Đăng ký

### Hotel APIs
- **`GET /api/hotels`**: Lấy danh sách khách sạn
- **`POST /api/hotels`**: Thêm khách sạn mới

### Booking APIs
- **`POST /api/bookings/hotel`**: Đặt phòng khách sạn
- **`POST /api/bookings/tour`**: Đặt tour du lịch

...(liệt kê đầy đủ các API khác)

## 8. Auth & phân quyền
Dự án sử dụng Spring Security và JWT để xác thực và phân quyền:
- Người dùng đăng nhập nhận được JWT.
- JWT được gửi kèm trong header `Authorization` của các request.
- Middleware kiểm tra JWT và phân quyền dựa trên role (`USER`, `ADMIN`, ...).

## 9. Troubleshooting
### Lỗi thường gặp
1. **Thiếu biến môi trường**:
   - Mô tả: Server không khởi động được do thiếu biến môi trường.
   - Giải pháp: Kiểm tra file `.env` và bổ sung đầy đủ các biến.

2. **Lỗi kết nối DB**:
   - Mô tả: Không kết nối được cơ sở dữ liệu.
   - Giải pháp: Kiểm tra cấu hình `DB_HOST`, `DB_PORT`, `DB_USER`, `DB_PASSWORD`.

3. **JWT invalid/expired**:
   - Mô tả: Token không hợp lệ hoặc đã hết hạn.
   - Giải pháp: Đăng nhập lại để lấy token mới.

4. **CORS**:
   - Mô tả: Lỗi chính sách CORS khi gọi API từ frontend.
   - Giải pháp: Kiểm tra cấu hình CORS trong Spring Boot.

---

Nếu có bất kỳ vấn đề nào, vui lòng liên hệ đội ngũ phát triển.