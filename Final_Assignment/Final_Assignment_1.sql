-- Bài tập cuối học phần 1: Database quản lý điểm học sinh
DROP DATABASE IF EXISTS student_mark_management;
CREATE DATABASE student_mark_management;
USE student_mark_management;

-- Question 1: Tạo table với các ràng buộc và kiểu dữ liệu, thêm ít nhất 3 bản ghi vào table
CREATE TABLE student (
	id INT AUTO_INCREMENT PRIMARY KEY,
	`name` VARCHAR(100) NOT NULL,
	age TINYINT UNSIGNED NOT NULL,
	gender TINYINT CHECK (gender IN (0, 1)), -- 0: Male, 1: Female, NULL: Unknown
	INDEX idx_student_name (`name`)
);

CREATE TABLE `subject` (
	id INT AUTO_INCREMENT PRIMARY KEY,
	`name` VARCHAR(100) NOT NULL UNIQUE
);

-- subject_id không khai báo FOREIGN KEY: đề yêu cầu trigger SubjectUpdateID tự đổi subject_id khi đổi subject.id.
-- Nếu có FOREIGN KEY (không CASCADE) thì MySQL chặn UPDATE subject.id bằng lỗi 1451 trước khi trigger kịp chạy.
CREATE TABLE student_subject (
	student_id INT NOT NULL,
	subject_id INT NOT NULL,
	mark DECIMAL(4, 2) NOT NULL CHECK (mark BETWEEN 0 AND 10),
	`date` DATE NOT NULL,
	PRIMARY KEY (student_id, subject_id, `date`),
	INDEX idx_student_subject_subject_id (subject_id),
	FOREIGN KEY (student_id) REFERENCES student(id)
);

INSERT INTO student (`name`, age, gender)
VALUES
(N'Nguyễn Văn An', 18, 0),
(N'Trần Thị Bình', 17, 1),
(N'Lê Minh Cường', 18, NULL),
(N'Nguyễn Văn An', 16, 0);

INSERT INTO `subject` (`name`)
VALUES
('Math'),
('Physics'),
('Chemistry'),
('English');

INSERT INTO student_subject (student_id, subject_id, mark, `date`)
VALUES
(1, 1, 8.5, '2024-05-10'),
(2, 1, 7.0, '2024-05-10'),
(3, 1, 9.0, '2024-05-10'),
(1, 2, 6.5, '2024-05-12'),
(2, 2, 8.0, '2024-05-12'),
(3, 3, 5.5, '2024-05-15'),
(4, 2, 7.5, '2024-05-12');

-- Question 2: Viết lệnh để
-- a) Lấy tất cả các môn học không có bất kì điểm nào
SELECT s.*
FROM `subject` s
LEFT JOIN student_subject ss ON s.id = ss.subject_id
WHERE ss.subject_id IS NULL;

-- b) Lấy danh sách các môn học có ít nhất 2 điểm
SELECT s.id, s.`name`, COUNT(ss.mark) AS mark_count
FROM `subject` s
JOIN student_subject ss ON s.id = ss.subject_id
GROUP BY s.id, s.`name`
HAVING COUNT(ss.mark) >= 2;

-- Question 3: Tạo view có tên là "StudentInfo"
DROP VIEW IF EXISTS StudentInfo;
CREATE VIEW StudentInfo AS
SELECT st.id AS student_id,
	sj.id AS subject_id,
	st.`name` AS student_name,
	st.age AS student_age,
	CASE st.gender
		WHEN 0 THEN 'Male'
		WHEN 1 THEN 'Female'
		ELSE 'Unknow'
	END AS student_gender,
	sj.`name` AS subject_name,
	ss.mark,
	ss.`date`
FROM student_subject ss
JOIN student st ON ss.student_id = st.id
JOIN `subject` sj ON ss.subject_id = sj.id;

SELECT * FROM StudentInfo;

-- Question 4: Không sử dụng On Update Cascade & On Delete Cascade
-- a) Trigger SubjectUpdateID: đổi subject.id thì student_subject.subject_id đổi theo
DROP TRIGGER IF EXISTS SubjectUpdateID;
DELIMITER $$
CREATE TRIGGER SubjectUpdateID
AFTER UPDATE ON `subject`
FOR EACH ROW
BEGIN
	IF NEW.id <> OLD.id THEN
		UPDATE student_subject
		SET subject_id = NEW.id
		WHERE subject_id = OLD.id;
	END IF;
END$$
DELIMITER ;

-- Test Question 4a
UPDATE `subject` SET id = 10 WHERE id = 1;
SELECT * FROM student_subject WHERE subject_id IN (1, 10);

-- b) Trigger StudentDeleteID: xóa student thì các dòng student_subject của student đó bị xóa theo
-- Phải là BEFORE DELETE: xóa con trước, nếu không FOREIGN KEY student_id sẽ chặn việc xóa student
DROP TRIGGER IF EXISTS StudentDeleteID;
DELIMITER $$
CREATE TRIGGER StudentDeleteID
BEFORE DELETE ON student
FOR EACH ROW
BEGIN
	DELETE FROM student_subject
	WHERE student_id = OLD.id;
END$$
DELIMITER ;

-- Test Question 4b
DELETE FROM student WHERE id = 3;
SELECT * FROM student_subject WHERE student_id = 3;

-- Question 5: Store procedure xóa tất cả thông tin liên quan tới học sinh có cùng tên với parameter
-- Nhập student name = "*" thì xóa tất cả học sinh
-- Thông tin trong student_subject được trigger StudentDeleteID xóa theo
DROP PROCEDURE IF EXISTS sp_delete_student_by_name;
DELIMITER $$
CREATE PROCEDURE sp_delete_student_by_name(IN in_student_name VARCHAR(100))
BEGIN
	IF in_student_name = '*' THEN
		DELETE FROM student
		WHERE id > 0; -- WHERE theo KEY column để chạy được cả khi MySQL Workbench bật safe update mode
	ELSE
		DELETE FROM student
		WHERE `name` = in_student_name;
	END IF;
END$$
DELIMITER ;

-- Test Question 5
CALL sp_delete_student_by_name(N'Nguyễn Văn An');
SELECT * FROM student;
SELECT * FROM student_subject;

CALL sp_delete_student_by_name('*');
SELECT COUNT(*) AS student_count FROM student;
SELECT COUNT(*) AS student_subject_count FROM student_subject;
