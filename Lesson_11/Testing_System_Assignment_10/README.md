# Testing System Assignment 10 (Assignment Day 11 - JDBC)

Project Maven (mysql-connector-j 9.1.0). Import vào Eclipse bằng **File → Import → Existing Maven Projects**.

## Chuẩn bị
1. Tạo database bằng `Lesson_2/Testing_System_Assignment_2.sql` ở branch `MySQL`.
2. Chạy `sql/sp_delete_department.sql` để tạo procedure cho Exercise 3.
3. Sửa `src/main/resources/database.properties` cho đúng `url`, `username`, `password` của máy bạn.

## Chạy
| Exercise | Program | Nội dung |
|---|---|---|
| 1. Basic | `Program1` | Q1 connect, Q2 in position, Q3 tạo position, Q4 đổi tên position id = 5 thành "Dev", Q5 xóa position theo id |
| 2. CRUD + 3. Procedure | `Program2` | `DepartmentDao` Q1–Q7, `AccountDao` Q8 (list và get by id có tên department), menu 8 là `deleteDepartmentUsingProcedure` |
| 4. Transaction | `Program4` | Xóa account của phòng ban 3 rồi xóa phòng ban 3, lỗi thì `rollback` |
| 5. JdbcUtils | `Program5` | `isConnectedForTesting`, `connect` (dùng lại connection đang mở), `disconnect` |

## Kết quả khi chạy với data của Testing_System_Assignment_2.sql
- **Exercise 1 - Q4:** table `position` đã có sẵn `Dev` và cột `position_name` là `UNIQUE`, nên đổi id = 5 thành `Dev` sẽ báo `Duplicate entry 'Dev'`. Chương trình bắt lỗi và in message ra.
- **Exercise 4:** account id 4 thuộc phòng ban 3 đang là `creator_id` của `exam`, `question`, `group`, nên B1 lỗi foreign key và transaction được `rollback`. Đã kiểm tra trong DB: account và phòng ban 3 vẫn còn nguyên.
- **Xóa department đang có account:** MySQL báo lỗi foreign key, chương trình in message ra.
