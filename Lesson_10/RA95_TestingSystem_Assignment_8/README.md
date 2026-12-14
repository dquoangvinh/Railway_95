# Java – Assignment 8 (lớp Railway 95)

- **Exercise 1 (Annotations @Deprecated):** cùng đề với Assignment Day 10, đã làm ở `../Testing_System_Assignment_9` (chạy `Program2`).
- **Exercise 2 (Benefit management):** chạy `main.Application`.

Cấu trúc package theo Guidelines của đề:
- `entities`: `Benefit` (abstract, có `input()`), `Voucher`, `TelephoneConsultant`
- `utils`: `Validator`, `ConsoleInput` (dùng chung 1 `Scanner`)
- `service`: `BenefitManage` quản lý `List<Benefit>`
- `main`: `Application`

Business rules:
- `startDate`, `endDate` đúng định dạng `dd/MM/yyyy`. Ngày không tồn tại như `31/02/2026` bị từ chối. `endDate` được bỏ trống và không được trước `startDate`.
- `displayFormat` chỉ nhận `QRCODE`, `BARCODE`, `ORIGINAL`, không phân biệt hoa thường.
- `code` gồm đúng 6 ký tự, phải có cả chữ và số, và không được trùng (dùng để tìm voucher khi update).
- Benefit hết hạn khi `endDate != null` và `endDate <= ngày hiện tại`. Telephone Consultant còn hiệu lực khi `endDate == null` hoặc `endDate > ngày hiện tại`. Report chỉ in những cái còn hiệu lực và có `duration > 10`.
- Update voucher theo code: nhập lại toàn bộ thông tin, giữ nguyên code.
