# Đáp án thi lý thuyết Java (FE_JV_1 - JAVA 01, 30 câu)

Các câu có đoạn code (3, 7, 13, 17, 18, 19, 21, 26) mình đã gõ lại y như đề và compile/chạy thử bằng JDK 21 để kiểm tra đáp án.

| Câu | Đáp án | Giải thích |
|---|---|---|
| 1 | B | `void` là kiểu trả về, không phải access modifier |
| 2 | D | Code có thể sinh exception đặt trong `try` |
| 3 | B | `b = b + 10` lỗi compile: `b + 10` là `int`, gán về `byte` bị lossy conversion. `b += 10` tự ép kiểu nên compile được |
| 4 | B | `20 < 55` nên `z = j = 55` |
| 5 | D | `char` trong Java là 2 byte (UTF-16) |
| 6 | A | Constructor không có kiểu trả về; `final` không dùng được cho constructor |
| 7 | A | Mảng 0 phần tử hợp lệ, `numbers.length` = 0 (`length` là field, không phải method) |
| 8 | A | Nội dung nằm trong chuỗi nên in ra nguyên văn `// Looks like a comment.` |
| 9 | A | Constructor được gọi tự động khi `new` object |
| 10 | B | `short` 16 bit: -32768 đến 32767 |
| 11 | A | DriverManager, Driver, Connection, Statement, ResultSet |
| 12 | A | Java đa kế thừa qua interface |
| 13 | B | In ra `1 5 8 2`. `Collections.reverse` đổi chỗ bằng `ListIterator.set()`, không làm thay đổi `modCount`, nên iterator tạo trước đó vẫn duyệt tiếp được và thấy list đã đảo |
| 14 | B | `static` thuộc về class |
| 15 | C | Theo bộ đề: interface là kiểu đặc biệt của abstract class (toàn method abstract). Nói chính xác thì interface là một reference type riêng, không phải class |
| 16 | A | JDBC |
| 17 | C | Biến kiểu `A` trỏ tới object `Two`, gọi method đã override nên in `Class Two method1` |
| 18 | D | Lỗi compile: `B` kế thừa `final class A`, và câu lệnh `System.out.println` nằm trực tiếp trong thân class |
| 19 | B | Lỗi compile ở line 5: `modifier final not allowed here` (constructor không được `final`) |
| 20 | B | `finally` |
| 21 | D | Class có method abstract thì bản thân class phải là abstract |
| 22 | C | Câu 3 và 4 đúng: implement nhiều interface, chỉ extend 1 class |
| 23 | B | Chia số nguyên cho 0 ném `ArithmeticException` |
| 24 | C | `Connection` |
| 25 | B | Polymorphism: in `I am a Student` |
| 26 | B | In ra 1. Chỉ cập nhật khi `>` (không phải `>=`) nên giữ vị trí số 5 đầu tiên |
| 27 | C | Kết nối → thực thi query → nhận kết quả → đóng kết nối |
| 28 | B | Cột trong `ResultSet` đánh số từ 1 |
| 29 | C | 8 kiểu primitive: byte, short, int, long, float, double, char, boolean (`String` không phải primitive) |
| 30 | C | `executeUpdate()` dùng cho INSERT, UPDATE, DELETE |
