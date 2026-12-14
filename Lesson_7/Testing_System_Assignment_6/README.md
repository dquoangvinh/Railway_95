# Testing System Assignment 6 (Assignment Day 07)

- Exercise 1 (Debug): xem folder `../Debug` (code đã sửa + `README.md` trả lời từng ý).
- Exercise 2 (Exception): chạy `com.vti.frontend.Program2`.

| Question | Code |
|---|---|
| 1, 2 | `Exercise2.divide()`: catch `ArithmeticException` in "cannot divide 0", `finally` in "divide completed!" |
| 3 | `Exercise2.question3()`: catch `ArrayIndexOutOfBoundsException` và in thông tin lỗi |
| 4 | `Exercise2.getIndex(int)` |
| 5 | `Exercise2.inputAge()`: nhập 1 lần, sai thì in thông báo và trả về -1 |
| 6 | `Exercise2.inputAgeUntilValid()`: nhập lại tới khi đúng |
| 7, 8 | `utils/ScannerUtils`: `inputInt`, `inputFloat`, `inputDouble`, `inputString` |
| 9 | Constructor không tham số của `Department`, `Position` tự nhập dữ liệu |
| 10 | Constructor của `Group` hỏi có thêm accounts không, mỗi account là 1 object mới |
| 11 | `InvalidAgeInputingException`, `Account.inputAge()` |
| 12 | `Account.inputAccountAge()`, được gọi trong constructor của `Account` |

`ScannerUtils` dùng chung 1 `Scanner(System.in)` cho cả chương trình. Nếu mỗi class tự tạo `Scanner` riêng thì các Scanner tranh nhau buffer của `System.in` và dễ mất dòng nhập.
