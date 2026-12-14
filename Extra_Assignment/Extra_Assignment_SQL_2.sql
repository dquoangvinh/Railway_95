-- Extra Assignment SQL 2: Hệ thống quản lý giao hàng nhanh tại Đà Nẵng
-- Ghi chú về data mẫu của đề:
--   - Mã thành viên trong đề lúc ghi TV0001, lúc ghi TV001 -> thống nhất dùng TV001 để FOREIGN KEY khớp nhau
--   - CHITIET_DONHANG.MaLoaiMatHang trong đề ghi "thong thuong" (không có trong LOAIMATHANG)
--     -> quần áo dùng MH001 (Quan ao), mỹ phẩm dùng MH002 (My pham)
DROP DATABASE IF EXISTS giao_hang_nhanh;
CREATE DATABASE giao_hang_nhanh;
USE giao_hang_nhanh;

-- Tạo table
CREATE TABLE LOAIMATHANG (
	MaLoaiMatHang VARCHAR(10) PRIMARY KEY,
	TenLoaiMatHang VARCHAR(50) NOT NULL
);

CREATE TABLE KHOANGTHOIGIAN (
	MaKhoangThoiGian VARCHAR(10) PRIMARY KEY,
	MoTa VARCHAR(50) NOT NULL
);

CREATE TABLE KHUVUC (
	MaKhuVuc VARCHAR(10) PRIMARY KEY,
	TenKhuVuc VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE DICHVU (
	MaDichVu VARCHAR(10) PRIMARY KEY,
	TenDichVu VARCHAR(100) NOT NULL
);

CREATE TABLE THANHVIENGIAOHANG (
	MaThanhVienGiaoHang VARCHAR(10) PRIMARY KEY,
	TenThanhVienGiaoHang VARCHAR(50) NOT NULL,
	NgaySinh DATE,
	GioiTinh ENUM('Nam', 'Nu'),
	SoDTThanhVien VARCHAR(15),
	DiaChiThanhVien VARCHAR(100)
);

CREATE TABLE DANGKYGIAOHANG (
	MaThanhVienGiaoHang VARCHAR(10) NOT NULL,
	MaKhoangThoiGianDKGiaoHang VARCHAR(10) NOT NULL,
	PRIMARY KEY (MaThanhVienGiaoHang, MaKhoangThoiGianDKGiaoHang),
	FOREIGN KEY (MaThanhVienGiaoHang) REFERENCES THANHVIENGIAOHANG(MaThanhVienGiaoHang),
	FOREIGN KEY (MaKhoangThoiGianDKGiaoHang) REFERENCES KHOANGTHOIGIAN(MaKhoangThoiGian)
);

CREATE TABLE KHACHHANG (
	MaKhachHang VARCHAR(10) PRIMARY KEY,
	MaKhuVuc VARCHAR(10) NOT NULL,
	TenKhachHang VARCHAR(50) NOT NULL,
	TenCuaHang VARCHAR(50),
	SoDTKhachHang VARCHAR(15),
	DiaChiEmail VARCHAR(100),
	DiaChiNhanHang VARCHAR(100),
	INDEX idx_khachhang_ten (TenKhachHang),
	FOREIGN KEY (MaKhuVuc) REFERENCES KHUVUC(MaKhuVuc)
);

CREATE TABLE DONHANG_GIAOHANG (
	MaDonHangGiaoHang VARCHAR(10) PRIMARY KEY,
	MaKhachHang VARCHAR(10) NOT NULL,
	MaThanhVienGiaoHang VARCHAR(10), -- NULL: đơn chưa có shipper nhận
	MaDichVu VARCHAR(10) NOT NULL,
	MaKhuVucGiaoHang VARCHAR(10) NOT NULL,
	TenNguoiNhan VARCHAR(50) NOT NULL,
	DiaChiGiaoHang VARCHAR(100) NOT NULL,
	SoDTNguoiNhan VARCHAR(15) NOT NULL,
	MaKhoangThoiGianGiaoHang VARCHAR(10),
	NgayGiaoHang DATE,
	PhuongThucThanhToan VARCHAR(30),
	TrangThaiPheDuyet VARCHAR(30),
	TrangThaiGiaoHang VARCHAR(30),
	FOREIGN KEY (MaKhachHang) REFERENCES KHACHHANG(MaKhachHang),
	FOREIGN KEY (MaThanhVienGiaoHang) REFERENCES THANHVIENGIAOHANG(MaThanhVienGiaoHang),
	FOREIGN KEY (MaDichVu) REFERENCES DICHVU(MaDichVu),
	FOREIGN KEY (MaKhuVucGiaoHang) REFERENCES KHUVUC(MaKhuVuc),
	FOREIGN KEY (MaKhoangThoiGianGiaoHang) REFERENCES KHOANGTHOIGIAN(MaKhoangThoiGian)
);

CREATE TABLE CHITIET_DONHANG (
	MaDonHangGiaoHang VARCHAR(10) NOT NULL,
	TenSanPhamDuocGiao VARCHAR(100) NOT NULL,
	SoLuong INT NOT NULL CHECK (SoLuong > 0),
	TrongLuong DECIMAL(6, 2), -- kg
	MaLoaiMatHang VARCHAR(10) NOT NULL,
	TienThuHo DECIMAL(12, 0), -- VND
	PRIMARY KEY (MaDonHangGiaoHang, TenSanPhamDuocGiao),
	FOREIGN KEY (MaDonHangGiaoHang) REFERENCES DONHANG_GIAOHANG(MaDonHangGiaoHang),
	FOREIGN KEY (MaLoaiMatHang) REFERENCES LOAIMATHANG(MaLoaiMatHang)
);

-- Thêm data theo đề
INSERT INTO LOAIMATHANG (MaLoaiMatHang, TenLoaiMatHang)
VALUES
('MH001', 'Quan ao'),
('MH002', 'My pham'),
('MH003', 'Do gia dung'),
('MH004', 'Do dien tu');

INSERT INTO KHOANGTHOIGIAN (MaKhoangThoiGian, MoTa)
VALUES
('TG001', '7h - 9h AM'),
('TG002', '9h - 11h AM'),
('TG003', '1h - 3h PM'),
('TG004', '3h - 5h PM'),
('TG005', '7h - 9h30 PM');

INSERT INTO KHUVUC (MaKhuVuc, TenKhuVuc)
VALUES
('KV001', 'Son Tra'),
('KV002', 'Lien Chieu'),
('KV003', 'Ngu Hanh Son'),
('KV004', 'Hai Chau'),
('KV005', 'Thanh Khe');

INSERT INTO DICHVU (MaDichVu, TenDichVu)
VALUES
('DV001', 'Giao hang nguoi nhan tra tien phi'),
('DV002', 'Giao hang nguoi gui tra tien phi'),
('DV003', 'Giao hang cong ich (khong tinh phi)');

INSERT INTO THANHVIENGIAOHANG (MaThanhVienGiaoHang, TenThanhVienGiaoHang, NgaySinh, GioiTinh, SoDTThanhVien, DiaChiThanhVien)
VALUES
('TV001', 'Nguyen Van A', '1995-11-20', 'Nam', '0905111111', '23 Ong ich Khiem'),
('TV002', 'Nguyen Van B', '1992-12-26', 'Nu', '0905111112', '234 Ton Duc Thang'),
('TV003', 'Nguyen Van C', '1990-11-30', 'Nu', '0905111113', '45 Hoang Dieu'),
('TV004', 'Nguyen Van D', '1995-07-08', 'Nam', '0905111114', '23/33 Ngu Hanh Son'),
('TV005', 'Nguyen Van E', '1991-02-04', 'Nam', '0905111115', '56 Dinh Thi Dieu');

INSERT INTO DANGKYGIAOHANG (MaThanhVienGiaoHang, MaKhoangThoiGianDKGiaoHang)
VALUES
('TV001', 'TG004'),
('TV002', 'TG005'),
('TV003', 'TG001'),
('TV003', 'TG002'),
('TV003', 'TG003');

INSERT INTO KHACHHANG (MaKhachHang, MaKhuVuc, TenKhachHang, TenCuaHang, SoDTKhachHang, DiaChiEmail, DiaChiNhanHang)
VALUES
('KH001', 'KV001', 'Le Thi A', 'Cua hang 1', '0905111111', 'alethi@gmail.com', '80 Pham Phu Thai'),
('KH002', 'KV001', 'Nguyen Van B', 'Cua hang 2', '0905111112', 'bnguyenvan@gmail.com', '100 Phan Tu'),
('KH003', 'KV002', 'Le Thi B', 'Cua hang 3', '0905111113', 'blethi@gmail.com', '23 An Thuong 18'),
('KH004', 'KV002', 'Nguyen Van C', 'Cua hang 4', '0905111114', 'cnguyenvan@gmail.com', '67 Ngo The Thai'),
('KH005', 'KV001', 'Le Thi D', 'Cua hang 5', '0905111115', 'dlethi@gmail.com', '100 Chau Thi Vinh Te');

INSERT INTO DONHANG_GIAOHANG (MaDonHangGiaoHang, MaKhachHang, MaThanhVienGiaoHang, MaDichVu, MaKhuVucGiaoHang, TenNguoiNhan, DiaChiGiaoHang, SoDTNguoiNhan, MaKhoangThoiGianGiaoHang, NgayGiaoHang, PhuongThucThanhToan, TrangThaiPheDuyet, TrangThaiGiaoHang)
VALUES
('DH0001', 'KH001', 'TV001', 'DV001', 'KV001', 'Pham Van A', '30 Hoang Van Thu', '0905111111', 'TG004', '2016-10-10', 'Tien mat', 'Da phe duyet', 'Da giao hang'),
('DH0002', 'KH001', 'TV002', 'DV001', 'KV005', 'Pham Van B', '15 Le Dinh Ly', '0905111112', 'TG005', '2016-12-23', 'Tien mat', 'Da phe duyet', 'Chua giao hang'),
('DH0003', 'KH002', 'TV003', 'DV001', 'KV005', 'Pham Van C', '23 Le Dinh Duong', '0905111113', 'TG001', '2017-04-08', 'Tien mat', 'Da phe duyet', 'Da giao hang'),
('DH0004', 'KH003', 'TV001', 'DV003', 'KV002', 'Pham Van D', '45 Pham Phu Thai', '0905111114', 'TG002', '2015-10-11', 'Chuyen khoan', 'Da phe duyet', 'Da giao hang'),
('DH0005', 'KH003', 'TV005', 'DV003', 'KV003', 'Pham Van E', '78 Hoang Dieu', '0905111115', 'TG003', '2017-04-04', 'Chuyen khoan', 'Chua phe duyet', NULL);

INSERT INTO CHITIET_DONHANG (MaDonHangGiaoHang, TenSanPhamDuocGiao, SoLuong, TrongLuong, MaLoaiMatHang, TienThuHo)
VALUES
('DH0001', 'Ao len', 2, 0.25, 'MH001', 200000),
('DH0001', 'Quan au', 1, 0.25, 'MH001', 350000),
('DH0002', 'Ao thun', 1, 0.25, 'MH001', 1000000),
('DH0002', 'Ao Khoac', 3, 0.25, 'MH001', 2000000),
('DH0003', 'Sua duong the', 2, 0.25, 'MH002', 780000),
('DH0003', 'Kem tay da chet', 3, 0.5, 'MH002', 150000),
('DH0003', 'Kem duong ban dem', 4, 0.25, 'MH002', 900000);

-- CẬP NHẬT
-- Câu 1: Xóa những khách hàng có tên là "Le Thi A"
-- Xóa dữ liệu con trước (chi tiết đơn -> đơn hàng -> khách hàng) để không vi phạm FOREIGN KEY
START TRANSACTION;

DELETE FROM CHITIET_DONHANG
WHERE MaDonHangGiaoHang IN (
	SELECT dh.MaDonHangGiaoHang
	FROM DONHANG_GIAOHANG dh
	JOIN KHACHHANG kh ON dh.MaKhachHang = kh.MaKhachHang
	WHERE kh.TenKhachHang = 'Le Thi A'
);

DELETE FROM DONHANG_GIAOHANG
WHERE MaKhachHang IN (
	SELECT MaKhachHang
	FROM KHACHHANG
	WHERE TenKhachHang = 'Le Thi A'
);

DELETE FROM KHACHHANG
WHERE TenKhachHang = 'Le Thi A';

COMMIT;

-- Câu 2: Cập nhật những khách hàng đang thường trú ở khu vực "Son Tra" thành khu vực "Ngu Hanh Son"
UPDATE KHACHHANG
SET MaKhuVuc = (SELECT MaKhuVuc FROM KHUVUC WHERE TenKhuVuc = 'Ngu Hanh Son')
WHERE MaKhuVuc = (SELECT MaKhuVuc FROM KHUVUC WHERE TenKhuVuc = 'Son Tra');

-- TRUY VẤN
-- Câu 3: Liệt kê những thành viên (shipper) có họ tên bắt đầu là ký tự 'Tr' và có độ dài ít nhất là 25 ký tự (kể cả ký tự trắng)
SELECT *
FROM THANHVIENGIAOHANG
WHERE TenThanhVienGiaoHang LIKE 'Tr%'
	AND CHAR_LENGTH(TenThanhVienGiaoHang) >= 25;

-- Câu 4: Liệt kê những đơn hàng có NgayGiaoHang nằm trong năm 2017 và có khu vực giao hàng là "Hai Chau"
SELECT dh.*
FROM DONHANG_GIAOHANG dh
JOIN KHUVUC kv ON dh.MaKhuVucGiaoHang = kv.MaKhuVuc
WHERE YEAR(dh.NgayGiaoHang) = 2017
	AND kv.TenKhuVuc = 'Hai Chau';

-- Câu 5: Liệt kê các đơn hàng có trạng thái "Da giao hang"
-- Sắp xếp tăng dần theo NgayGiaoHang và giảm dần theo PhuongThucThanhToan
SELECT dh.MaDonHangGiaoHang,
	dh.MaThanhVienGiaoHang,
	tv.TenThanhVienGiaoHang,
	dh.NgayGiaoHang,
	dh.PhuongThucThanhToan
FROM DONHANG_GIAOHANG dh
JOIN THANHVIENGIAOHANG tv ON dh.MaThanhVienGiaoHang = tv.MaThanhVienGiaoHang
WHERE dh.TrangThaiGiaoHang = 'Da giao hang'
ORDER BY dh.NgayGiaoHang ASC, dh.PhuongThucThanhToan DESC;

-- Câu 6: Liệt kê những thành viên có giới tính là "Nam" và chưa từng được giao hàng lần nào
SELECT tv.*
FROM THANHVIENGIAOHANG tv
WHERE tv.GioiTinh = 'Nam'
	AND NOT EXISTS (
		SELECT 1
		FROM DONHANG_GIAOHANG dh
		WHERE dh.MaThanhVienGiaoHang = tv.MaThanhVienGiaoHang
	);

-- Câu 7: Liệt kê họ tên của những khách hàng đang có trong hệ thống, họ tên trùng nhau thì chỉ hiển thị 1 lần
-- Cách 1: DISTINCT
SELECT DISTINCT TenKhachHang
FROM KHACHHANG;

-- Cách 2: GROUP BY
SELECT TenKhachHang
FROM KHACHHANG
GROUP BY TenKhachHang;

-- Câu 8: Liệt kê thông tin đơn hàng của tất cả các khách hàng đang có trong hệ thống
-- LEFT JOIN để khách hàng chưa có đơn nào vẫn được hiển thị
SELECT kh.MaKhachHang,
	kh.TenKhachHang,
	kh.DiaChiNhanHang,
	dh.MaDonHangGiaoHang,
	dh.PhuongThucThanhToan,
	dh.TrangThaiGiaoHang
FROM KHACHHANG kh
LEFT JOIN DONHANG_GIAOHANG dh ON kh.MaKhachHang = dh.MaKhachHang;

-- Câu 9: Liệt kê những thành viên giao hàng có giới tính là "Nu" và từng giao hàng cho 10 khách hàng khác nhau
-- ở khu vực giao hàng là "Hai Chau"
SELECT tv.MaThanhVienGiaoHang, tv.TenThanhVienGiaoHang
FROM THANHVIENGIAOHANG tv
JOIN DONHANG_GIAOHANG dh ON tv.MaThanhVienGiaoHang = dh.MaThanhVienGiaoHang
JOIN KHUVUC kv ON dh.MaKhuVucGiaoHang = kv.MaKhuVuc
WHERE tv.GioiTinh = 'Nu'
	AND kv.TenKhuVuc = 'Hai Chau'
GROUP BY tv.MaThanhVienGiaoHang, tv.TenThanhVienGiaoHang
HAVING COUNT(DISTINCT dh.MaKhachHang) >= 10;

-- Câu 10: Liệt kê những khách hàng đã từng yêu cầu giao hàng tại khu vực "Lien Chieu"
-- và chưa từng được một thành viên giao hàng nào có giới tính là "Nam" nhận giao hàng
SELECT kh.*
FROM KHACHHANG kh
WHERE EXISTS (
		SELECT 1
		FROM DONHANG_GIAOHANG dh
		JOIN KHUVUC kv ON dh.MaKhuVucGiaoHang = kv.MaKhuVuc
		WHERE dh.MaKhachHang = kh.MaKhachHang
			AND kv.TenKhuVuc = 'Lien Chieu'
	)
	AND NOT EXISTS (
		SELECT 1
		FROM DONHANG_GIAOHANG dh
		JOIN THANHVIENGIAOHANG tv ON dh.MaThanhVienGiaoHang = tv.MaThanhVienGiaoHang
		WHERE dh.MaKhachHang = kh.MaKhachHang
			AND tv.GioiTinh = 'Nam'
	);
