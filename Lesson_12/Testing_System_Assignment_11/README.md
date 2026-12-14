# Testing System Assignment 11 (Assignment Day 12 - 3 tiers)

Project Maven, chạy `com.vti.frontend.Program` để mở menu demo.
Database và file `database.properties` chuẩn bị giống `Lesson_11/Testing_System_Assignment_10`.

## Cấu trúc
```
com.vti
├── entity          Account (chứa object Department, Position), Group (chứa object Account người tạo), Department, Position
├── utils           JdbcUtils, ScannerUtils (int, String, email, số điện thoại, password), FileManager, IOManager
├── backend
│   ├── presentationlayer   AccountController, GroupController      -> validation dữ liệu nhập vào
│   ├── businesslayer       IAccountService, AccountService, IGroupService, GroupService -> business logic (tồn tại, trùng)
│   └── datalayer           IAccountRepository, AccountRepository, IGroupRepository, GroupRepository, BaseRepository -> JDBC + xử lý SQLException
└── frontend        Program (khởi tạo các tầng), Menu (Exercise 4)
```

## Mapping câu hỏi
| Exercise | Nội dung |
|---|---|
| 1 | `getListAccounts()` đi qua Repository → Service → Controller, demo ở `Program` / `Menu` (chọn 1) |
| 2 | Interface cho repository và service; `createAccount`, `getListAccounts`, `getAccountByID`, `isAccountExists(String username)`, `isAccountExists(int id)`, `updateAccountByID`, `deleteAccount` |
| 3 | Controller: id > 0, không để trống, giới hạn độ dài, định dạng email, username không có dấu cách. Service: email / username trùng, account / department / position không tồn tại. Repository: đổi lỗi foreign key, unique thành message dễ hiểu |
| 4 | `Menu` |
| 5 | Tương tự cho `Group`. Xóa group thì xóa `group_account` trước rồi mới xóa `group`, trong 1 transaction |
| 6 | Project này dùng luôn làm template thi: JDBC + `database.properties`, `ScannerUtils` có sẵn email, số điện thoại, password, CRUD + menu, comment theo từng câu |
