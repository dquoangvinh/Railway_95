# Spring Framework

Bài tập Day 1 đến Day 8. Từ Day 1 đến Day 7 đề yêu cầu làm tiếp trên cùng 1 dự án Quản lý nhân viên, nên code nằm chung trong `QLNV`. Day 2 là lý thuyết. Day 8 là buổi review và demo dự án, không có đề riêng.

| Day | Câu | Làm ở đâu (trong `QLNV/src/main/java/com/vti`) |
|---|---|---|
| 1 | 1. Khởi tạo dự án 3 layer | Các package `entity`, `repository`, `service`, `controller` |
| 1 | 2. HelloController | `controller/HelloController` |
| 2 | 1, 2. SOLID, DI, IoC | [`Day_2/SOLID_DI_IoC.md`](Day_2/SOLID_DI_IoC.md) |
| 3+4 | 1. API Department | `entity/Department`, `DepartmentController`, `DepartmentService` |
| 3+4 | 2. API Position, cấu hình Enum | `entity/Position` (`@Enumerated(EnumType.STRING)`), `PositionController`, `PositionService` |
| 3+4 | 3. API Account, cấu hình khóa ngoại | `entity/Account` (`@ManyToOne`, `@JoinColumn`), `AccountController`, `AccountService` |
| 5 | 1. Paging, sort | `form/PageForm`, `utils/PageUtils` |
| 5 | 2. Search, filter | `specification/*`, `form/AccountFilterForm`, `form/DepartmentFilterForm` |
| 6 | 1. Validate Account | Điều kiện trên từng trường: `form/AccountForm*`. Điều kiện cần đọc database (trùng, tồn tại): `AccountService.validate` |
| 6 | 1. onDeleteCascade | `@OnDelete` trong `entity/Account`, `ON DELETE CASCADE` trong `sql/TestingSystem.sql` |
| 7 | 1. Xử lý exception | `exception/GlobalExceptionHandler`, định dạng lỗi `dto/ErrorResponse` |
| 7 | 2. Basic Authentication | `config/security/WebSecurityConfiguration`, `AccountDetailsService` |
| 7 | 3. JWT | `config/security/JwtService`, `JwtAuthenticationFilter`, `LoginController` |

## Chạy

Cần JDK 17 trở lên và MySQL 8.

1. Chạy `QLNV/sql/TestingSystem.sql` trong MySQL. **File này xóa và tạo lại database `TestingSystem`**, nếu đang có dữ liệu cần giữ thì backup trước.
2. Nếu MySQL không phải `root` / `root` thì đặt biến môi trường `DB_USERNAME`, `DB_PASSWORD`, hoặc sửa trong `application.properties`.
3. Mở folder `QLNV` bằng IntelliJ (project Maven), chạy `com.vti.QlnvApplication`. Server ở `http://localhost:8080`.

Mọi account mẫu có password `123456`. `Username1` là ADMIN, từ `Username2` đến `Username12` là USER.

## Test

- **Postman**: Import `QLNV/postman/QLNV.postman_collection.json`, có đủ request của từng Day. Muốn Run cả collection thì chạy lại file SQL trước, vì các request có sẵn id và số lượng của dữ liệu mẫu.
- **Test tự động**: `mvn test` trong folder `QLNV`. Dùng database H2 trong bộ nhớ nên không cần bật MySQL.

## API

| Method | URL | Quyền | Ghi chú |
|---|---|---|---|
| GET | `/api/v1/hello`, `/api/v1/hello/greet?name=Vinh` | Tất cả | |
| POST | `/api/v1/login` | Tất cả | Gửi username, password để lấy JWT |
| GET | `/api/v1/login` | Đã đăng nhập | Thông tin người đang đăng nhập |
| GET | `/api/v1/departments` | Đã đăng nhập | `page`, `size`, `sort`, `search`, `hasAccount` |
| POST, PUT, DELETE | `/api/v1/departments`, `/{id}` | ADMIN | |
| GET, DELETE | `/api/v1/positions`, `/{id}` | Xem: đã đăng nhập. Xóa: ADMIN | |
| GET | `/api/v1/accounts` | Đã đăng nhập | `page`, `size`, `sort`, `search`, `departmentId`, `positionName`, `role`, `minCreateDate`, `maxCreateDate` |
| GET | `/api/v1/accounts/{id}` | Đã đăng nhập | |
| POST, PUT, DELETE | `/api/v1/accounts`, `/{id}` | ADMIN | |

Khi tạo hoặc sửa account, gửi **đúng 1 trong 2**: `departmentId` để gán vào phòng đã có, hoặc `departmentName` để tạo phòng mới.

## Khác với lời giải tham khảo

| Lời giải tham khảo | Trong dự án này | Lý do |
|---|---|---|
| Spring Boot 2.5, `javax.*` | Spring Boot 4.1, `jakarta.*` | Bản 2.5 đã hết hỗ trợ. Từ Spring Boot 3, package đổi thành `jakarta` |
| `extends WebSecurityConfigurerAdapter` | Bean `SecurityFilterChain` | Class cũ đã bị xóa từ Spring Security 6 |
| `Account.department` có `CascadeType.REMOVE` | `@OnDelete` ở khóa ngoại | Với `CascadeType.REMOVE`, xóa 1 account sẽ xóa luôn phòng ban của người đó |
| Trả lỗi mặc định của Spring | `ErrorResponse` | Đề Day 7 yêu cầu 1 định dạng chung |

Xóa department hoặc position sẽ xóa luôn các account thuộc về nó, theo yêu cầu onDeleteCascade của Day 6. Dự án thật thường chặn việc xóa khi còn nhân viên.
