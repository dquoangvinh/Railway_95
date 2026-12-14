-- Question 1: khởi tạo database, table user và data employee & manager
DROP DATABASE IF EXISTS final_exam;
CREATE DATABASE final_exam CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE final_exam;

-- 1 table user cho cả 2 loại: manager có exp_in_year (pro_skill = NULL), employee có pro_skill (exp_in_year = NULL)
CREATE TABLE `user` (
	id INT AUTO_INCREMENT PRIMARY KEY,
	full_name VARCHAR(100) NOT NULL,
	email VARCHAR(100) NOT NULL UNIQUE,
	`password` CHAR(64) NOT NULL, -- lưu SHA-256 (hex) của password, không lưu password gốc
	exp_in_year TINYINT UNSIGNED NULL,
	pro_skill VARCHAR(50) NULL,
	project_id INT NOT NULL,
	`role` ENUM('MANAGER', 'EMPLOYEE') NOT NULL,
	INDEX idx_user_project_role (project_id, `role`),
	CONSTRAINT chk_user_role_fields CHECK (
		(`role` = 'MANAGER' AND exp_in_year IS NOT NULL AND pro_skill IS NULL)
		OR (`role` = 'EMPLOYEE' AND pro_skill IS NOT NULL AND exp_in_year IS NULL)
	)
);

-- Password demo của tất cả user đều là "Abc@123"
INSERT INTO `user` (full_name, email, `password`, exp_in_year, pro_skill, project_id, `role`)
VALUES
('Nguyễn Văn Nam', 'nguyen.vannam@vti.com.vn', SHA2('Abc@123', 256), 5, NULL, 1, 'MANAGER'),
('Trần Thị Hoa', 'tran.thihoa@vti.com.vn', SHA2('Abc@123', 256), 3, NULL, 2, 'MANAGER'),
('Lê Văn Đức', 'le.vanduc@vti.com.vn', SHA2('Abc@123', 256), 7, NULL, 3, 'MANAGER'),
('Phạm Minh Anh', 'pham.minhanh@vti.com.vn', SHA2('Abc@123', 256), NULL, 'dev', 1, 'EMPLOYEE'),
('Hoàng Thu Trang', 'hoang.thutrang@vti.com.vn', SHA2('Abc@123', 256), NULL, 'test', 1, 'EMPLOYEE'),
('Vũ Quốc Bảo', 'vu.quocbao@vti.com.vn', SHA2('Abc@123', 256), NULL, 'java', 1, 'EMPLOYEE'),
('Đỗ Thanh Hà', 'do.thanhha@vti.com.vn', SHA2('Abc@123', 256), NULL, 'sql', 2, 'EMPLOYEE'),
('Bùi Văn Long', 'bui.vanlong@vti.com.vn', SHA2('Abc@123', 256), NULL, 'dev', 2, 'EMPLOYEE'),
('Ngô Thị Mai', 'ngo.thimai@vti.com.vn', SHA2('Abc@123', 256), NULL, 'test', 3, 'EMPLOYEE'),
('Dương Quang Vinh', 'duong.quangvinh@vti.com.vn', SHA2('Abc@123', 256), NULL, 'java', 3, 'EMPLOYEE');
