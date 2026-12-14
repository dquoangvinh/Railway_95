-- Exercise 3 - B1: chạy file này trong MySQL trước khi demo Exercise 3
USE testing_system;

DROP PROCEDURE IF EXISTS sp_delete_department;
DELIMITER $$
CREATE PROCEDURE sp_delete_department(IN in_department_id INT)
BEGIN
	DELETE FROM department
	WHERE department_id = in_department_id;
END$$
DELIMITER ;
