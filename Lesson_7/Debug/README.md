# Assignment Day 07 - Exercise 1: Debug

## Question 1 (DebugExercise)

Mảng đầu vào: `{ -1, 1, 3, 5, -5, -8 }`

a) Đặt breakpoint trong vòng `for` của `getMaxValue` (code gốc, chưa sửa). Khi `i = 4`, `maxValue = -1`.
Code gốc dùng `numbers[i] < maxValue`, nên ở các vòng `i = 1, 2, 3` các số 1, 3, 5 đều không nhỏ hơn -1, `maxValue` giữ nguyên -1.

b) Khi đang dừng ở `i = 4`, vào tab **Variables** của Eclipse, chuột phải `maxValue` → **Change Value...** → nhập `5`.
Bấm Resume (F8) để chương trình chạy tiếp với giá trị mới.

c) Có 2 bug, đã sửa trong `DebugExercise/src/question1/Question1.java`:
1. `getMaxValue`: điều kiện `numbers[i] < maxValue` bị ngược dấu, đúng phải là `numbers[i] > maxValue`.
2. `getMinValue`: vòng lặp `i < numbers.length - 1` bỏ sót phần tử cuối (-8), đúng phải là `i < numbers.length`.

Kết quả sau khi sửa: `Max Value: 5`, `Min Value: -8`.

## Question 2 (Testing_System_Assignment_4_Debug)

Nguyên nhân: trong `Exercise5.question1_2()`, menu được in ra và `choose` được đọc **1 lần duy nhất ở ngoài** `while (true)`.
Sau lần chọn đầu tiên, giá trị `choose = 1` không bao giờ đổi, nên `switch` cứ chạy lại `case 1` (`qlcb.addCanBo()`).
Vì vậy hệ thống liên tục hỏi "Bạn muốn add bao nhiêu cán bộ".

Cách sửa: đưa đoạn in menu và `scanner.nextInt()` vào **bên trong** vòng `while (true)`.
Code đã sửa ở `Testing_System_Assignment_4_Debug/src/backend/Exercise5.java`.
