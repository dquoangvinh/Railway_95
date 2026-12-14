# Testing System Assignment 7 (Assignment Day 08)

Chạy các Program trong `com.vti.frontend`. Các file sinh ra khi chạy (txt, ser) nằm trong folder `data/`, tính từ thư mục chạy chương trình (trong Eclipse là thư mục project).

| Exercise | Program | Nội dung |
|---|---|---|
| 1. Static | `Program1` | Q1, Q2, Q4 college + quỹ lớp; Q3 `MyMath`; Q8 `HinhHoc` tối đa 5 hình (`HinhHocException`); Q9 `ScannerUtils` static |
| 1. Static | `Program1Question5To7` | Q5, Q6 đếm Student / PrimaryStudent / SecondaryStudent; Q7 tối đa 7 học sinh. Chạy riêng vì bộ đếm là static dùng chung cả chương trình |
| 2. Final | `Program2` | Q1 `PI` final; Q2 `id` final; Q3 `study()` final; Q4 `PrimaryStudent`, `SecondaryStudent` là final class |
| 3. File | `Program3` | `utils/FileManager` Q1–Q11. Q11 truyền link file vào args, ví dụ `https://www.w3.org/TR/PNG/iso_8859-1.txt`. Tải lại cùng tên sẽ thành `ten (1).txt`, `ten (2).txt` |
| 4. IO Stream | `Program4` | `utils/IOManager` Q1–Q4 |
| 5. Demo | `Program5` | Q1 ghi / đọc `StudentInformation.txt`; Q2 `MyException` + `LogUtils` lưu vào `Exception.ser` |
| 5. Demo | `ProgramLoDe` | Q3 bài lô đề (đề bài gốc ở Assignment Day 03 Extra) |

## Bài lô đề (Exercise 5 - Question 3)

Luật lấy từ Assignment Day 03 Extra:
- Đề = 2 số cuối giải đặc biệt. Trúng đề: tiền thắng = tiền cược × 70.
- Lô = 2 số cuối của cả 27 giải. Trúng lô: tiền thắng = (tiền cược / 23) × 80 × số nháy.

Chức năng:
- a, b, c: đăng ký (ADMIN / USER), đăng nhập, đăng xuất. Tài khoản lưu ở `data/lode/accounts.ser`.
- d: nạp tiền.
- e: admin quay thưởng 1 ngày, kết quả lưu ở `data/lode/results.ser`, trả thưởng luôn cho các lượt chơi của ngày đó.
- f: người dùng chơi đề / lô, lưu ở `data/lode/bets.ser`, có xem lịch sử chơi.
- g1: chỉ admin xem được bảng tất cả tài khoản, mật khẩu hiện `******`.
- g2: xem kết quả theo 1 ngày, hoặc lọc từ ngày nào tới ngày nào.
