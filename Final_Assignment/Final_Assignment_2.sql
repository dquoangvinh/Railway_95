-- Bài tập cuối học phần 2: Database quản lý thực tập của sinh viên
DROP DATABASE IF EXISTS ThucTap;
CREATE DATABASE ThucTap;
USE ThucTap;

-- Question 1: Tạo table với các ràng buộc và kiểu dữ liệu, thêm ít nhất 3 bản ghi vào table
CREATE TABLE GiangVien (
	magv INT AUTO_INCREMENT PRIMARY KEY,
	hoten VARCHAR(100) NOT NULL,
	luong DECIMAL(12, 2) NOT NULL CHECK (luong >= 0)
);

CREATE TABLE SinhVien (
	masv INT AUTO_INCREMENT PRIMARY KEY,
	hoten VARCHAR(100) NOT NULL,
	namsinh SMALLINT NOT NULL,
	quequan VARCHAR(100)
);

CREATE TABLE DeTai (
	madt CHAR(10) PRIMARY KEY,
	tendt VARCHAR(100) NOT NULL,
	kinhphi DECIMAL(12, 2) CHECK (kinhphi >= 0),
	NoiThucTap VARCHAR(100)
);

-- Question 5 được cấu hình tại đây: ON DELETE CASCADE trên masv
CREATE TABLE HuongDan (
	id INT AUTO_INCREMENT PRIMARY KEY,
	masv INT NOT NULL UNIQUE, -- mỗi sinh viên chỉ làm 1 đề tài
	madt CHAR(10) NOT NULL,
	magv INT NOT NULL,
	ketqua DECIMAL(4, 2) CHECK (ketqua BETWEEN 0 AND 10),
	FOREIGN KEY (masv) REFERENCES SinhVien(masv) ON DELETE CASCADE,
	FOREIGN KEY (madt) REFERENCES DeTai(madt),
	FOREIGN KEY (magv) REFERENCES GiangVien(magv)
);

INSERT INTO GiangVien (hoten, luong)
VALUES
('Tran Son', 15000000),
('Nguyen Thi Lan', 18000000),
('Le Van Hai', 20000000);

INSERT INTO SinhVien (hoten, namsinh, quequan)
VALUES
('Le Van Son', 2002, 'Nghe An'),
('Nguyen Thi Mai', 2003, 'Thanh Hoa'),
('Bui Xuan Duc', 2002, 'Ha Noi'),
('Nguyen Van Tung', 2003, 'Nam Dinh'),
('Le Khanh Linh', 2001, 'Ha Tinh');

INSERT INTO DeTai (madt, tendt, kinhphi, NoiThucTap)
VALUES
('DT01', 'GIS', 1000000, 'Nghe An'),
('DT02', 'ARC GIS', 1500000, 'Nam Dinh'),
('DT03', 'CONG NGHE SINH HOC', 2000000, 'Ha Noi'),
('DT04', 'PHAN MEM QUAN LY', 1200000, 'Ha Noi');

INSERT INTO HuongDan (masv, madt, magv, ketqua)
VALUES
(1, 'DT03', 1, 8.5),
(2, 'DT03', 2, 7.0),
(3, 'DT01', 3, 9.0);

-- Question 2: Viết lệnh để
-- a) Lấy tất cả các sinh viên chưa có đề tài hướng dẫn
SELECT sv.*
FROM SinhVien sv
LEFT JOIN HuongDan hd ON sv.masv = hd.masv
WHERE hd.masv IS NULL;

-- b) Lấy ra số sinh viên làm đề tài 'CONG NGHE SINH HOC'
SELECT COUNT(hd.masv) AS so_sinh_vien
FROM HuongDan hd
JOIN DeTai dt ON hd.madt = dt.madt
WHERE dt.tendt = 'CONG NGHE SINH HOC';

-- Question 3: Tạo view "SinhVienInfo": mã số, họ tên và tên đề tài
-- Sinh viên chưa có đề tài thì tên đề tài in ra "Chưa có"
DROP VIEW IF EXISTS SinhVienInfo;
CREATE VIEW SinhVienInfo AS
SELECT sv.masv,
	sv.hoten,
	COALESCE(dt.tendt, N'Chưa có') AS tendt
FROM SinhVien sv
LEFT JOIN HuongDan hd ON sv.masv = hd.masv
LEFT JOIN DeTai dt ON hd.madt = dt.madt;

SELECT * FROM SinhVienInfo;

-- Question 4: Trigger cho table SinhVien: insert sinh viên có năm sinh <= 1900 thì báo "năm sinh phải > 1900"
DROP TRIGGER IF EXISTS trg_check_namsinh_before_insert;
DELIMITER $$
CREATE TRIGGER trg_check_namsinh_before_insert
BEFORE INSERT ON SinhVien
FOR EACH ROW
BEGIN
	IF NEW.namsinh <= 1900 THEN
		SIGNAL SQLSTATE '45000'
		SET MESSAGE_TEXT = 'năm sinh phải > 1900';
	END IF;
END$$
DELIMITER ;

-- Test Question 4 (lệnh dưới sẽ báo lỗi 1644: năm sinh phải > 1900)
-- INSERT INTO SinhVien (hoten, namsinh, quequan) VALUES ('Test Sinh Vien', 1900, 'Ha Noi');

-- Question 5: Đã cấu hình ON DELETE CASCADE cho HuongDan.masv khi tạo table ở Question 1
-- Nếu table đã tạo sẵn mà chưa có CASCADE thì đổi bằng ALTER TABLE như sau:
-- ALTER TABLE HuongDan DROP FOREIGN KEY <tên_foreign_key_cũ>;
-- ALTER TABLE HuongDan ADD CONSTRAINT fk_huongdan_sinhvien
-- 	FOREIGN KEY (masv) REFERENCES SinhVien(masv) ON DELETE CASCADE;

-- Test Question 5
DELETE FROM SinhVien WHERE masv = 1;
SELECT * FROM HuongDan;
