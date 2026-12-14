# Testing System Assignment 9 (Assignment Day 10)

- **Exercise 1 (Internationalization):** file đề `Assignment_DAY_10.docx` chỉ có tiêu đề, không có câu hỏi nào nên chưa có code.
- **Exercise 2 (Annotations):** chạy `com.vti.frontend.Program2`.
  - Q1: `new Date(2020 - 1900, 5 - 1, 18)` dùng constructor đã `@Deprecated`, tắt cảnh báo bằng `@SuppressWarnings("deprecation")`.
  - Q2: `Student.getId()` được đánh dấu `@Deprecated`, Javadoc `@deprecated` hướng người sau sang getter mới `getMSV()`.
- **Exercise 3 (Inner class):** đã làm ở `Lesson_6/Testing_System_Assignment_5` (`CPU`, `Car`, `OuterClass`, `NgayThangNam`, chạy `Program3`).
  Bổ sung cho đáp án Q3, Q4 ở README Lesson_6: nếu `MainClass` viết đúng như ảnh trong đề, tức là không `import OuterClass.InnerClass` và khai báo kiểu `InnerClass` trần, thì chương trình **lỗi compile** `cannot find symbol: InnerClass`. Lý do: `InnerClass` là class lồng trong `OuterClass`, ở class khác phải gọi là `OuterClass.InnerClass` hoặc import nó vào. Q4 với `GioPhutGiay` cũng y như vậy.
  Khi đã sửa thành `OuterClass.InnerClass innerClass = outerClass.new InnerClass();` thì Q3 in ra 2 lần "Đây là inner class". Tương tự, Q4 in ra "Ngày: 31/10/2017" và "Giờ: 10:15:30".
