-- Extra Assignment SQL 1: Database ThucTap quản lý thực tập nghề nghiệp của sinh viên
DROP DATABASE IF EXISTS ThucTap_Extra;
CREATE DATABASE ThucTap_Extra;
USE ThucTap_Extra;

-- Tạo table (kiểu dữ liệu theo đề) và thêm data cho table
CREATE TABLE Khoa (
	makhoa CHAR(10) PRIMARY KEY,
	tenkhoa CHAR(30) NOT NULL UNIQUE,
	dienthoai CHAR(10)
);

CREATE TABLE GiangVien (
	magv INT PRIMARY KEY,
	hotengv CHAR(30) NOT NULL,
	luong DECIMAL(5, 2),
	makhoa CHAR(10) NOT NULL,
	FOREIGN KEY (makhoa) REFERENCES Khoa(makhoa)
);

CREATE TABLE SinhVien (
	masv INT PRIMARY KEY,
	hotensv CHAR(30) NOT NULL,
	makhoa CHAR(10) NOT NULL,
	namsinh INT,
	quequan CHAR(30),
	FOREIGN KEY (makhoa) REFERENCES Khoa(makhoa)
);

CREATE TABLE DeTai (
	madt CHAR(10) PRIMARY KEY,
	tendt CHAR(30) NOT NULL,
	kinhphi INT,
	NoiThucTap CHAR(30)
);

CREATE TABLE HuongDan (
	masv INT PRIMARY KEY, -- mỗi sinh viên chỉ thực tập 1 đề tài
	madt CHAR(10) NOT NULL,
	magv INT NOT NULL,
	ketqua DECIMAL(5, 2),
	FOREIGN KEY (masv) REFERENCES SinhVien(masv),
	FOREIGN KEY (madt) REFERENCES DeTai(madt),
	FOREIGN KEY (magv) REFERENCES GiangVien(magv)
);

INSERT INTO Khoa (makhoa, tenkhoa, dienthoai)
VALUES
('Geo', 'DIA LY va QLTN', '3855413'),
('Math', 'TOAN', '3855411'),
('Bio', 'CONG NGHE SINH HOC', '3855412');

INSERT INTO GiangVien (magv, hotengv, luong, makhoa)
VALUES
(11, 'Thanh Binh', 700, 'Geo'),
(12, 'Thu Huong', 500, 'Math'),
(13, 'Chu Vinh', 650, 'Geo'),
(14, 'Le Thi Ly', 500, 'Bio'),
(15, 'Tran Son', 900, 'Math');

INSERT INTO SinhVien (masv, hotensv, makhoa, namsinh, quequan)
VALUES
(1, 'Le Van Son', 'Bio', 2002, 'Nghe An'),
(2, 'Nguyen Thi My', 'Geo', 2002, 'Thanh Hoa'),
(3, 'Bui Xuan Duc', 'Math', 2003, 'Ha Noi'),
(4, 'Nguyen Van Tung', 'Bio', NULL, 'Ha Tinh'),
(5, 'Le Khanh Linh', 'Bio', 2001, 'Ha Nam'),
(6, 'Tran Khac Trong', 'Geo', 2002, 'Thanh Hoa'),
(7, 'Le Thi Van', 'Math', NULL, NULL),
(8, 'Hoang Van Duc', 'Bio', 2003, 'Nghe An');

INSERT INTO DeTai (madt, tendt, kinhphi, NoiThucTap)
VALUES
('Dt01', 'GIS', 100, 'Nghe An'),
('Dt02', 'ARC GIS', 500, 'Nam Dinh'),
('Dt03', 'Spatial DB', 100, 'Ha Tinh'),
('Dt04', 'MAP', 300, 'Quang Binh');

INSERT INTO HuongDan (masv, madt, magv, ketqua)
VALUES
(1, 'Dt01', 13, 8),
(2, 'Dt03', 14, 0),
(3, 'Dt03', 12, 10),
(5, 'Dt04', 14, 7),
(6, 'Dt01', 14, NULL),
(7, 'Dt04', 11, 10),
(8, 'Dt03', 15, 6);

-- Câu 1: Đưa ra thông tin gồm mã số, họ tên và tên khoa của tất cả các giảng viên
SELECT gv.magv, gv.hotengv, k.tenkhoa
FROM GiangVien gv
JOIN Khoa k ON gv.makhoa = k.makhoa;

-- Câu 2: Đưa ra thông tin gồm mã số, họ tên và tên khoa của các giảng viên của khoa 'DIA LY va QLTN'
SELECT gv.magv, gv.hotengv, k.tenkhoa
FROM GiangVien gv
JOIN Khoa k ON gv.makhoa = k.makhoa
WHERE k.tenkhoa = 'DIA LY va QLTN';

-- Câu 3: Cho biết số sinh viên của khoa 'CONG NGHE SINH HOC'
SELECT COUNT(sv.masv) AS so_sinh_vien
FROM SinhVien sv
JOIN Khoa k ON sv.makhoa = k.makhoa
WHERE k.tenkhoa = 'CONG NGHE SINH HOC';

-- Câu 4: Đưa ra danh sách gồm mã số, họ tên và tuổi của các sinh viên khoa 'TOAN'
SELECT sv.masv, sv.hotensv, YEAR(CURDATE()) - sv.namsinh AS tuoi
FROM SinhVien sv
JOIN Khoa k ON sv.makhoa = k.makhoa
WHERE k.tenkhoa = 'TOAN';

-- Câu 5: Cho biết số giảng viên của khoa 'CONG NGHE SINH HOC'
SELECT COUNT(gv.magv) AS so_giang_vien
FROM GiangVien gv
JOIN Khoa k ON gv.makhoa = k.makhoa
WHERE k.tenkhoa = 'CONG NGHE SINH HOC';

-- Câu 6: Cho biết thông tin về sinh viên không tham gia thực tập
SELECT sv.*
FROM SinhVien sv
LEFT JOIN HuongDan hd ON sv.masv = hd.masv
WHERE hd.masv IS NULL;

-- Câu 7: Đưa ra mã khoa, tên khoa và số giảng viên của mỗi khoa
SELECT k.makhoa, k.tenkhoa, COUNT(gv.magv) AS so_giang_vien
FROM Khoa k
LEFT JOIN GiangVien gv ON k.makhoa = gv.makhoa
GROUP BY k.makhoa, k.tenkhoa;

-- Câu 8: Cho biết số điện thoại của khoa mà sinh viên có tên 'Le van son' đang theo học
SELECT k.dienthoai
FROM Khoa k
JOIN SinhVien sv ON k.makhoa = sv.makhoa
WHERE sv.hotensv = 'Le van son';

-- Câu 9: Cho biết mã số và tên của các đề tài do giảng viên 'Tran son' hướng dẫn
SELECT DISTINCT dt.madt, dt.tendt
FROM DeTai dt
JOIN HuongDan hd ON dt.madt = hd.madt
JOIN GiangVien gv ON hd.magv = gv.magv
WHERE gv.hotengv = 'Tran son';

-- Câu 10: Cho biết tên đề tài không có sinh viên nào thực tập
SELECT dt.tendt
FROM DeTai dt
LEFT JOIN HuongDan hd ON dt.madt = hd.madt
WHERE hd.madt IS NULL;

-- Câu 11: Cho biết mã số, họ tên, tên khoa của các giảng viên hướng dẫn từ 3 sinh viên trở lên
SELECT gv.magv, gv.hotengv, k.tenkhoa
FROM GiangVien gv
JOIN Khoa k ON gv.makhoa = k.makhoa
JOIN HuongDan hd ON gv.magv = hd.magv
GROUP BY gv.magv, gv.hotengv, k.tenkhoa
HAVING COUNT(hd.masv) >= 3;

-- Câu 12: Cho biết mã số, tên đề tài của đề tài có kinh phí cao nhất
SELECT madt, tendt
FROM DeTai
WHERE kinhphi = (SELECT MAX(kinhphi) FROM DeTai);

-- Câu 13: Cho biết mã số và tên các đề tài có nhiều hơn 2 sinh viên tham gia thực tập
SELECT dt.madt, dt.tendt
FROM DeTai dt
JOIN HuongDan hd ON dt.madt = hd.madt
GROUP BY dt.madt, dt.tendt
HAVING COUNT(hd.masv) > 2;

-- Câu 14: Đưa ra mã số, họ tên và điểm của các sinh viên khoa 'DIALY và QLTN' (chính là khoa 'DIA LY va QLTN')
SELECT sv.masv, sv.hotensv, hd.ketqua
FROM SinhVien sv
JOIN Khoa k ON sv.makhoa = k.makhoa
LEFT JOIN HuongDan hd ON sv.masv = hd.masv
WHERE k.tenkhoa = 'DIA LY va QLTN';

-- Câu 15: Đưa ra tên khoa, số lượng sinh viên của mỗi khoa
SELECT k.tenkhoa, COUNT(sv.masv) AS so_sinh_vien
FROM Khoa k
LEFT JOIN SinhVien sv ON k.makhoa = sv.makhoa
GROUP BY k.makhoa, k.tenkhoa;

-- Câu 16: Cho biết thông tin về các sinh viên thực tập tại quê nhà
SELECT sv.*
FROM SinhVien sv
JOIN HuongDan hd ON sv.masv = hd.masv
JOIN DeTai dt ON hd.madt = dt.madt
WHERE sv.quequan = dt.NoiThucTap;

-- Câu 17: Hãy cho biết thông tin về những sinh viên chưa có điểm thực tập
SELECT sv.*
FROM SinhVien sv
JOIN HuongDan hd ON sv.masv = hd.masv
WHERE hd.ketqua IS NULL;

-- Câu 18: Đưa ra danh sách gồm mã số, họ tên các sinh viên có điểm thực tập bằng 0
SELECT sv.masv, sv.hotensv
FROM SinhVien sv
JOIN HuongDan hd ON sv.masv = hd.masv
WHERE hd.ketqua = 0;
