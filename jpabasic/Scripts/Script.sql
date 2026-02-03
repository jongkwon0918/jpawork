SELECT * FROM BASICENTITY_JK;
UPDATE BASICENTITY_JK SET weight=0.0;
SELECT * FROM MEMBER_ENTITY_JK;
SELECT * FROM USER_CONS_COLUMNS WHERE TABLE_NAME='MEMBER_ENTITY_JK';

SELECT * FROM department_jk;
SELECT * FROM department_jk_employee_jk;
SELECT * FROM employee_jk;
DROP TABLE department_jk_employee_jk;

SELECT * FROM student_jk;
SELECT * FROM LESSON_jk;

-- 1. 학생 시퀀스 초기화 (1부터 다시 시작)
ALTER SEQUENCE seq_studentno_JK RESTART WITH 1;

-- 2. 수업 시퀀스 초기화 (1부터 다시 시작)
ALTER SEQUENCE seq_lessonNo_JK RESTART WITH 1;

SELECT * FROM product_jk;
SELECT * FROM customer_jk;
SELECT * FROM product_customer_jk;
SELECT * FROM CART_JK;
SELECT * FROM COMPOSE_JK;


SELECT * FROM MEMBER;
FROM product_jk 
JOIN product_customer_jk ON productNo=product_ref
JOIN customer_jk ON customerno=customer_ref;