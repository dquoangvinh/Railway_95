-- Database của dự án QLNV. Dựa trên file DB_TestingSystem.txt của Day 1, có thêm:
--   * Account.Password, Account.Role: dùng cho đăng nhập và phân quyền (Day 7)
--   * ON DELETE CASCADE ở 2 khóa ngoại của Account (Day 6)
-- CHÚ Ý: file này xóa và tạo lại database TestingSystem.
SET NAMES utf8mb4;
DROP DATABASE IF EXISTS TestingSystem;
CREATE DATABASE TestingSystem CHARACTER SET utf8mb4;
USE TestingSystem;

CREATE TABLE `Department` (
	DepartmentID	TINYINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
	DepartmentName	VARCHAR(30) NOT NULL UNIQUE KEY
);

CREATE TABLE `Position` (
	PositionID		TINYINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
	PositionName	ENUM('Dev', 'Test', 'Scrum_Master', 'PM') NOT NULL UNIQUE KEY
);

CREATE TABLE `Account` (
	AccountID		TINYINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
	Email			VARCHAR(50) NOT NULL UNIQUE KEY,
	Username		VARCHAR(50) NOT NULL UNIQUE KEY,
	FullName		VARCHAR(50) NOT NULL,
	DepartmentID	TINYINT UNSIGNED NOT NULL,
	PositionID		TINYINT UNSIGNED NOT NULL,
	CreateDate		DATETIME DEFAULT NOW(),
	`Password`		VARCHAR(100) NOT NULL,
	`Role`			ENUM('ADMIN', 'USER') NOT NULL DEFAULT 'USER',
	FOREIGN KEY (DepartmentID) REFERENCES `Department` (DepartmentID) ON DELETE CASCADE,
	FOREIGN KEY (PositionID) REFERENCES `Position` (PositionID) ON DELETE CASCADE
);

INSERT INTO `Department` (DepartmentName)
VALUES	('Marketing'), ('Sale'), ('Bảo vệ'), ('Nhân sự'), ('Kỹ thuật'), ('Tài chính'),
		('Phó giám đốc'), ('Giám đốc'), ('Thư kí'), ('No person'), ('Bán hàng');

INSERT INTO `Position` (PositionName)
VALUES	('Dev'), ('Test'), ('Scrum_Master'), ('PM');

-- Password của mọi account mẫu là 123456, đã mã hóa bằng BCrypt
SET @password = '$2a$10$Yyvp2ZE8EI3.sXndG1tWHedPuQSM9s5d9.oZ9winpUCNiw0wP7InW';

INSERT INTO `Account` (Email, Username, FullName, DepartmentID, PositionID, CreateDate, `Password`, `Role`)
VALUES	('Email1@gmail.com',	'Username1',	'Fullname1',	5,	1,	'2020-03-05',	@password,	'ADMIN'),
		('Email2@gmail.com',	'Username2',	'Fullname2',	1,	2,	'2020-03-05',	@password,	'USER'),
		('Email3@gmail.com',	'Username3',	'Fullname3',	2,	2,	'2020-03-07',	@password,	'USER'),
		('Email4@gmail.com',	'Username4',	'Fullname4',	3,	4,	'2020-03-08',	@password,	'USER'),
		('Email5@gmail.com',	'Username5',	'Fullname5',	4,	4,	'2020-03-10',	@password,	'USER'),
		('Email6@gmail.com',	'Username6',	'Fullname6',	6,	3,	'2020-04-05',	@password,	'USER'),
		('Email7@gmail.com',	'Username7',	'Fullname7',	2,	2,	NULL,			@password,	'USER'),
		('Email8@gmail.com',	'Username8',	'Fullname8',	8,	1,	'2020-04-07',	@password,	'USER'),
		('Email9@gmail.com',	'Username9',	'Fullname9',	2,	2,	'2020-04-07',	@password,	'USER'),
		('Email10@gmail.com',	'Username10',	'Fullname10',	10,	1,	'2020-04-09',	@password,	'USER'),
		('Email11@gmail.com',	'Username11',	'Fullname11',	10,	1,	DEFAULT,		@password,	'USER'),
		('Email12@gmail.com',	'Username12',	'Fullname12',	10,	1,	DEFAULT,		@password,	'USER');
