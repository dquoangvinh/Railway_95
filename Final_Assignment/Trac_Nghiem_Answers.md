# Đáp án Trắc nghiệm lý thuyết MySQL (Trắc nghiệm 1, 2, 3)

Ghi chú:
- Câu "Which of these return a result to the client?": đáp án theo bộ đề là **Stored functions**. Lý do bộ đề đưa ra: function trả về kết quả của 1 phép tính và dùng được trong biểu thức, còn procedure không "return" trực tiếp. Thực tế MySQL vẫn cho procedure trả result set về client bằng `SELECT` bên trong procedure.
- Câu "How many values can be returned from a stored procedure?": đáp án theo bộ đề là **0**. Procedure không có `RETURN` giá trị như function, chỉ trả dữ liệu ra ngoài qua tham số `OUT` / `INOUT` hoặc result set.
- Câu chọn bảng B từ bảng A và câu đếm số dòng `SELECT DISTINCT` đã được chạy thử trên MySQL 8.0.

## Trắc nghiệm 1

| Câu | Đáp án | Giải thích ngắn |
|---|---|---|
| 1 | A | Subquery lồng được nhiều cấp |
| 2 | A | `LIKE` đi với `WHERE` |
| 3 | C | `INSERT INTO Persons VALUES (...)` |
| 4 | B | `UPDATE ... SET ... WHERE ...` |
| 5 | D | JOIN được nhiều bảng |
| 6 | B | Foreign key liên kết 2 bảng |
| 7 | C | MySQL là RDBMS |
| 8 | A | `WHERE` lọc kết quả JOIN |
| 9 | B | FK xử lý được delete/update qua `ON DELETE` / `ON UPDATE` |
| 10 | D | `ORDER BY department_code` ra đúng bảng B; `GROUP BY` gộp dòng (và lỗi 1055 với `ONLY_FULL_GROUP_BY`) |
| 11 | B | `AUTO_INCREMENT` dùng với số nguyên |
| 12 | B | Liệt kê đủ 4 cột và giá trị đúng thứ tự cột |
| 13 | B | `xyz (abc)`: abc là tên cột của view |
| 14 | D | View dùng JOIN để lấy từ nhiều bảng |
| 15 | B | 3 dòng: TV28/TV28W và TV32/TV32W trùng tên + giá nên `DISTINCT` gộp lại |
| 16 | A | Theo bộ đề: stored functions (xem ghi chú) |
| 17 | C | Trigger chạy khi table bị INSERT/UPDATE/DELETE |
| 18 | D | `SELECT employee_name ... WHERE salary >= 10000` |
| 19 | B | `LEFT JOIN` để nhân viên không có supervisor vẫn hiện |
| 20 | B | Function trả về đúng 1 giá trị |
| 21 | A | Theo bộ đề: 0 (xem ghi chú) |
| 22 | C | `INOUT` |
| 23 | A | `UNION ALL` không tốn công loại trùng, gộp rồi mới COUNT/SUM nên ra 1 dòng tổng |
| 24 | D | MySQL không hỗ trợ trigger trên view |
| 25 | C | `DROP TRIGGER` |
| 26 | A | `SMALLINT` = 2 byte = 16 bit |
| 27 | C | `INT` (4 byte) lớn nhất trong 4 lựa chọn |
| 28 | A | Cả 3 loại đều là trigger |
| 29 | A | `YYYY-MM-DD HH:MI:SS` |
| 30 | B | Dữ liệu lưu trong tables |

## Trắc nghiệm 2

| Câu | Đáp án | Giải thích ngắn |
|---|---|---|
| 1 | C | MySQL là RDBMS |
| 2 | B | Dữ liệu lưu trong tables |
| 3 | B | `AUTO_INCREMENT` bắt đầu từ 1 |
| 4 | A | 16 bit |
| 5 | B | `LEFT JOIN Employees s ON e.ReportsTo = s.EmployeeId` |
| 6 | B | Sai: tham số của function chỉ là input |
| 7 | B | `CREATE DATABASE IF NOT EXISTS` |
| 8 | D | `ORDER BY department_code` |
| 9 | C | `INT` |
| 10 | A | `YYYY-MM-DD` |
| 11 | B | Cột JOIN cùng tên hay khác tên đều được |
| 12 | A | View chọn được 1 phần các cột |
| 13 | B | Tên cột của view |
| 14 | B | JOIN |
| 15 | B | Sai: view đơn giản (không GROUP BY, DISTINCT, aggregate...) update được |
| 16 | C | `INOUT` |
| 17 | C | Trigger |
| 18 | B | Liệt kê đủ 4 cột và giá trị đúng thứ tự cột |
| 19 | C | `ORDER BY` |
| 20 | B | 1 |
| 21 | A | Theo bộ đề: 0 (xem ghi chú) |
| 22 | C | `INOUT` |
| 23 | B | 3 dòng |
| 24 | D | views |
| 25 | C | `DROP` |
| 26 | D | `WHERE salary >= 10000` |
| 27 | C | `INT` |
| 28 | B | Trigger là 1 loại stored procedure đặc biệt |
| 29 | C | `FOR EACH ROW` |
| 30 | A | `UNION ALL` trong subquery rồi COUNT/SUM |

Lưu ý: câu 5 của Trắc nghiệm 2 trong đề bị đánh trùng chữ "A" ở lựa chọn thứ 3 (INNER JOIN); đáp án đúng là lựa chọn B (LEFT JOIN).

## Trắc nghiệm 3

| Câu | Đáp án | Giải thích ngắn |
|---|---|---|
| 1 | C | `ORDER BY` |
| 2 | A | `WHERE` |
| 3 | C | `INSERT INTO Persons VALUES (...)` |
| 4 | D | `ORDER BY department_code` |
| 5 | D | Nhiều bảng |
| 6 | B | Sai: tham số của function chỉ là input |
| 7 | B | Cùng tên hay khác tên đều được |
| 8 | A | `WHERE` |
| 9 | B | `UPDATE ... SET ... WHERE ...` |
| 10 | B | Liệt kê đủ 4 cột và giá trị đúng thứ tự cột |
| 11 | A | `HAVING` lọc nhóm |
| 12 | C | All |
| 13 | B | Tên cột của view |
| 14 | B | Foreign key |
| 15 | B | Sai: view đơn giản update được |
| 16 | A | Theo bộ đề: stored functions (xem ghi chú) |
| 17 | C | Trigger |
| 18 | B | `INT` |
| 19 | B | 3 dòng |
| 20 | B | 1 |
| 21 | A | Theo bộ đề: 0 (xem ghi chú) |
| 22 | C | `INOUT` |
| 23 | D | `WHERE salary >= 10000` |
| 24 | D | views |
| 25 | C | `DROP` |
| 26 | A | Đúng: INNER JOIN ghép các dòng khớp điều kiện ở 2 bảng |
| 27 | C | `INT` |
| 28 | B | `LEFT JOIN` |
| 29 | A | `YYYY-MM-DD HH:MI:SS` |
| 30 | A | `UNION ALL` trong subquery rồi COUNT/SUM |
