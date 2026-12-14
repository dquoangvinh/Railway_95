-- Extra Assignment 02
DROP DATABASE IF EXISTS employee_skill_management;
CREATE DATABASE employee_skill_management;
USE employee_skill_management;

-- Question 1: Tạo table với các ràng buộc và kiểu dữ liệu
CREATE TABLE department (
	department_number INT AUTO_INCREMENT PRIMARY KEY,
	department_name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE employee_table (
	employee_number INT AUTO_INCREMENT PRIMARY KEY,
	employee_name VARCHAR(100) NOT NULL,
	department_number INT NOT NULL,
	FOREIGN KEY (department_number) REFERENCES department(department_number)
);

CREATE TABLE employee_skill_table (
	employee_number INT NOT NULL,
	skill_code VARCHAR(20) NOT NULL,
	date_registered DATE NOT NULL,
	PRIMARY KEY (employee_number, skill_code),
	FOREIGN KEY (employee_number) REFERENCES employee_table(employee_number)
);

-- Question 2: Thêm ít nhất 10 bản ghi vào table
INSERT INTO department (department_name)
VALUES
('Sale'),
('Marketing'),
('Technical'),
('Accounting'),
('HR'),
('Finance'),
('Legal'),
('Security'),
('Design'),
('Support');

INSERT INTO employee_table (employee_name, department_number)
VALUES
(N'Nguyễn Văn An', 3),
(N'Trần Thị Bình', 3),
(N'Lê Văn Cường', 3),
(N'Phạm Thị Dung', 3),
(N'Hoàng Văn Em', 1),
(N'Ngô Thị Phương', 1),
(N'Đỗ Văn Giang', 2),
(N'Vũ Thị Hương', 4),
(N'Mai Văn Ích', 9),
(N'Trịnh Thị Kim', 10);

INSERT INTO employee_skill_table (employee_number, skill_code, date_registered)
VALUES
(1, 'Java', '2023-01-10'),
(1, 'SQL', '2023-02-15'),
(2, 'Java', '2023-03-01'),
(3, 'C#', '2023-03-20'),
(3, 'SQL', '2023-04-05'),
(4, 'Python', '2023-05-12'),
(5, 'Excel', '2023-06-01'),
(6, 'Java', '2023-06-18'),
(7, 'Photoshop', '2023-07-07'),
(8, 'Excel', '2023-08-08'),
(9, 'Figma', '2023-09-09'),
(10, 'SQL', '2023-10-10');

-- Question 3: Viết lệnh để lấy ra danh sách nhân viên (name) có skill Java
SELECT e.employee_name
FROM employee_table e
JOIN employee_skill_table es ON e.employee_number = es.employee_number
WHERE es.skill_code = 'Java';

-- Question 4: Viết lệnh để lấy ra danh sách các phòng ban có > 3 nhân viên
SELECT d.department_number, d.department_name, COUNT(e.employee_number) AS employee_count
FROM department d
JOIN employee_table e ON d.department_number = e.department_number
GROUP BY d.department_number, d.department_name
HAVING COUNT(e.employee_number) > 3;

-- Question 5: Viết lệnh để lấy ra danh sách nhân viên của mỗi phòng ban
SELECT d.department_number, d.department_name,
	GROUP_CONCAT(e.employee_name ORDER BY e.employee_number SEPARATOR ', ') AS employees
FROM department d
JOIN employee_table e ON d.department_number = e.department_number
GROUP BY d.department_number, d.department_name;

-- Question 6: Viết lệnh để lấy ra danh sách nhân viên có > 1 skills
SELECT e.employee_number, e.employee_name, COUNT(DISTINCT es.skill_code) AS skill_count
FROM employee_table e
JOIN employee_skill_table es ON e.employee_number = es.employee_number
GROUP BY e.employee_number, e.employee_name
HAVING COUNT(DISTINCT es.skill_code) > 1;
