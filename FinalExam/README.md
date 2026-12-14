# FinalExam - Java Core (JAVA Final Exam 4)

## Lý thuyết
Xem `Theory_Answers.md` (đề FE_JV_1, 30 câu).

## Thực hành
Mô hình 3-tiers, project Maven:

```
com.vti
├── entity        User (abstract), Manager, Employee, Role
├── utils         JdbcUtils, ScannerUtils, Validator, PasswordUtils
├── backend
│   ├── presentationlayer  UserController   -> kiểm tra email, password, project id
│   ├── businesslayer      IUserService, UserService -> băm password, xử lý login
│   └── datalayer          IUserRepository, UserRepository -> JDBC (PreparedStatement)
└── frontend      Program (login rồi mở menu), Function (in dạng table)
```

| Câu | Làm ở đâu |
|---|---|
| 1. Khởi tạo employee và manager | `sql/final_exam.sql`: 1 table `user`. Cột `role` là `MANAGER` / `EMPLOYEE`. Manager có `exp_in_year` và `pro_skill = NULL`, employee ngược lại. Có `CHECK` constraint để không insert sai |
| 2. Nhập id project, in employee | Menu 1 (`Function.showEmployeesByProject`) |
| 3. Manager của các project | Menu 2 (`Function.showManagers`) |
| 4. Login manager | Màn hình đầu tiên (`Function.login`). Email phải đúng định dạng, password dài 6 – 12 ký tự. Tài khoản employee không login được |

### Chạy
1. Chạy `sql/final_exam.sql` trong MySQL.
2. Sửa `username` / `password` MySQL trong `src/main/resources/database.properties`.
3. Chạy `com.vti.frontend.Program`. Tài khoản demo: `nguyen.vannam@vti.com.vn` / `Abc@123`. Mọi user trong data mẫu đều có password `Abc@123`.

Password lưu trong database dưới dạng SHA-256, không lưu password gốc. Đây là mức đủ cho bài thi; làm production thì nên dùng BCrypt hoặc PBKDF2 có salt.

### Nộp bài theo đề
- Đề yêu cầu up bài thực hành lên git với tên "FinalExam". Hiện bài nằm ở folder `FinalExam/` của branch `Java_Core`. Nếu anh Huân muốn repo riêng tên FinalExam thì copy folder này sang.
- Video 10 phút (giới thiệu bản thân, đọc hiểu đề, ý tưởng từng câu, demo) bạn tự quay.
