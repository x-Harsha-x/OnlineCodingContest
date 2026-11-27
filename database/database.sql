CREATE DATABASE IF NOT EXISTS online_coding_contest CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE online_coding_contest;
SET FOREIGN_KEY_CHECKS=0;
DROP TABLE IF EXISTS submissions; DROP TABLE IF EXISTS test_cases; DROP TABLE IF EXISTS problems; DROP TABLE IF EXISTS registrations; DROP TABLE IF EXISTS contests; DROP TABLE IF EXISTS users;
SET FOREIGN_KEY_CHECKS=1;
CREATE TABLE users(id INT AUTO_INCREMENT PRIMARY KEY,name VARCHAR(100) NOT NULL,email VARCHAR(150) NOT NULL UNIQUE,password_hash VARCHAR(255) NOT NULL,role ENUM('ADMIN','PARTICIPANT') NOT NULL DEFAULT 'PARTICIPANT',active BOOLEAN NOT NULL DEFAULT TRUE,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
CREATE TABLE contests(id INT AUTO_INCREMENT PRIMARY KEY,title VARCHAR(150) NOT NULL,description TEXT,start_at DATETIME NOT NULL,end_at DATETIME NOT NULL,active BOOLEAN NOT NULL DEFAULT TRUE,CHECK(end_at>start_at));
CREATE TABLE problems(id INT AUTO_INCREMENT PRIMARY KEY,contest_id INT NOT NULL,title VARCHAR(180) NOT NULL,description TEXT NOT NULL,sample_input TEXT,sample_output TEXT,marks INT NOT NULL DEFAULT 100 CHECK(marks>=0),demo_solution MEDIUMTEXT,FOREIGN KEY(contest_id) REFERENCES contests(id) ON DELETE CASCADE);
CREATE TABLE test_cases(id INT AUTO_INCREMENT PRIMARY KEY,problem_id INT NOT NULL,input_data TEXT,expected_output TEXT NOT NULL,is_sample BOOLEAN NOT NULL DEFAULT FALSE,FOREIGN KEY(problem_id) REFERENCES problems(id) ON DELETE CASCADE);
CREATE TABLE registrations(id INT AUTO_INCREMENT PRIMARY KEY,user_id INT NOT NULL,contest_id INT NOT NULL,registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,UNIQUE KEY uq_registration(user_id,contest_id),FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE CASCADE,FOREIGN KEY(contest_id) REFERENCES contests(id) ON DELETE CASCADE);
CREATE TABLE submissions(submission_id CHAR(36) PRIMARY KEY,user_id INT NOT NULL,problem_id INT NOT NULL,language VARCHAR(40) NOT NULL,source_code MEDIUMTEXT NOT NULL,status ENUM('QUEUED','PROCESSING','ACCEPTED','WRONG_ANSWER','ERROR') NOT NULL DEFAULT 'QUEUED',score INT NULL,result_message VARCHAR(500),submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE CASCADE,FOREIGN KEY(problem_id) REFERENCES problems(id) ON DELETE CASCADE,INDEX idx_user_submissions(user_id,submitted_at),INDEX idx_problem_status(problem_id,status));
-- Demo accounts: Admin@123 and Student@123. Hash format is PBKDF2WithHmacSHA256 (120,000 iterations).
INSERT INTO users(name,email,password_hash,role) VALUES
('System Administrator','admin@occ.local','MDEyMzQ1Njc4OWFiY2RlZg==:hqfKOXYV0KAsKAIAq2CPsL9pJ0zXaBXMHs7njSym9SE=','ADMIN'),
('Demo Participant','student@occ.local','YWJjZGVmMDEyMzQ1Njc4OQ==:GE2/8NdcS9UFzjyjlPc69VOja/yymWCxcnXv6/QqtAQ=','PARTICIPANT');
INSERT INTO contests(title,description,start_at,end_at,active) VALUES('Welcome Coding Challenge','Introductory demonstration contest',NOW()-INTERVAL 1 DAY,NOW()+INTERVAL 14 DAY,TRUE);
INSERT INTO problems(contest_id,title,description,sample_input,sample_output,marks,demo_solution) VALUES(1,'Hello World','Write a program that prints Hello World.','(no input)','Hello World',100,'// DEMO REFERENCE: replace this with your exact reference source before testing');
INSERT INTO test_cases(problem_id,input_data,expected_output,is_sample) VALUES(1,'','Hello World',TRUE), (1,'','Hello World',FALSE);
