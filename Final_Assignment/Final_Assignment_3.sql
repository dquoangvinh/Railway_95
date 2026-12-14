-- Bài tập cuối học phần 3: Database quản lý nhân viên
DROP DATABASE IF EXISTS employee_location_management;
CREATE DATABASE employee_location_management;
USE employee_location_management;

-- Question 1: Tạo table với các ràng buộc và kiểu dữ liệu, thêm ít nhất 3 bản ghi vào table
CREATE TABLE country (
	country_id INT AUTO_INCREMENT PRIMARY KEY,
	country_name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE location (
	location_id INT AUTO_INCREMENT PRIMARY KEY,
	street_address VARCHAR(200) NOT NULL,
	postal_code VARCHAR(20),
	country_id INT NOT NULL,
	FOREIGN KEY (country_id) REFERENCES country(country_id)
);

-- Question 4 được cấu hình tại đây: ON DELETE SET NULL trên location_id
CREATE TABLE employee (
	employee_id INT AUTO_INCREMENT PRIMARY KEY,
	full_name VARCHAR(100) NOT NULL,
	email VARCHAR(100) NOT NULL UNIQUE,
	location_id INT NULL,
	FOREIGN KEY (location_id) REFERENCES location(location_id) ON DELETE SET NULL
);

INSERT INTO country (country_name)
VALUES
('Viet Nam'),
('Japan'),
('Singapore');

INSERT INTO location (street_address, postal_code, country_id)
VALUES
('1 Trang Tien, Hoan Kiem, Ha Noi', '100000', 1),
('2 Le Duan, Quan 1, Ho Chi Minh', '700000', 1),
('3 Shibuya, Tokyo', '150-0002', 2),
('4 Orchard Road', '238801', 3);

INSERT INTO employee (full_name, email, location_id)
VALUES
('Nguyen Van A', 'nn01@gmail.com', 1),
('Tran Thi B', 'nn02@gmail.com', 1),
('Le Van C', 'nn03@gmail.com', 2),
('Tanaka Ken', 'tk01@gmail.com', 3),
('Tan Wei', 'tw01@gmail.com', 4);

-- Question 2: Viết lệnh để
-- a) Lấy tất cả các nhân viên thuộc Việt Nam
SELECT e.*
FROM employee e
JOIN location l ON e.location_id = l.location_id
JOIN country c ON l.country_id = c.country_id
WHERE c.country_name = 'Viet Nam';

-- b) Lấy ra tên quốc gia của employee có email là "nn03@gmail.com"
SELECT c.country_name
FROM employee e
JOIN location l ON e.location_id = l.location_id
JOIN country c ON l.country_id = c.country_id
WHERE e.email = 'nn03@gmail.com';

-- c) Thống kê mỗi country, mỗi location có bao nhiêu employee đang làm việc
SELECT c.country_name, l.location_id, l.street_address, COUNT(e.employee_id) AS employee_count
FROM country c
LEFT JOIN location l ON c.country_id = l.country_id
LEFT JOIN employee e ON l.location_id = e.location_id
GROUP BY c.country_id, c.country_name, l.location_id, l.street_address
ORDER BY c.country_id, l.location_id;

-- Question 3: Trigger cho table employee chỉ cho phép insert mỗi quốc gia có tối đa 10 employee
DROP TRIGGER IF EXISTS trg_max_10_employee_per_country;
DELIMITER $$
CREATE TRIGGER trg_max_10_employee_per_country
BEFORE INSERT ON employee
FOR EACH ROW
BEGIN
	DECLARE v_country_id INT;
	DECLARE v_employee_count INT;

	SELECT country_id INTO v_country_id
	FROM location
	WHERE location_id = NEW.location_id;

	SELECT COUNT(e.employee_id) INTO v_employee_count
	FROM employee e
	JOIN location l ON e.location_id = l.location_id
	WHERE l.country_id = v_country_id;

	IF v_employee_count >= 10 THEN
		SIGNAL SQLSTATE '45000'
		SET MESSAGE_TEXT = 'Mỗi quốc gia chỉ có tối đa 10 employee';
	END IF;
END$$
DELIMITER ;

-- Question 4: Đã cấu hình ON DELETE SET NULL cho employee.location_id khi tạo table ở Question 1
-- Nếu table đã tạo sẵn mà chưa có SET NULL thì đổi bằng ALTER TABLE như sau:
-- ALTER TABLE employee DROP FOREIGN KEY <tên_foreign_key_cũ>;
-- ALTER TABLE employee ADD CONSTRAINT fk_employee_location
-- 	FOREIGN KEY (location_id) REFERENCES location(location_id) ON DELETE SET NULL;

-- Test Question 4
DELETE FROM location WHERE location_id = 4;
SELECT * FROM employee WHERE email = 'tw01@gmail.com';
