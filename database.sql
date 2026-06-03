CREATE DATABASE quizdb;

USE quizdb;

CREATE TABLE users(
id INT PRIMARY KEY AUTO_INCREMENT,
username VARCHAR(50),
password VARCHAR(50)
);

INSERT INTO users(username,password)
VALUES('student','123');

CREATE TABLE questions(
id INT PRIMARY KEY AUTO_INCREMENT,
question VARCHAR(255),
option1 VARCHAR(100),
option2 VARCHAR(100),
option3 VARCHAR(100),
option4 VARCHAR(100),
answer VARCHAR(100)
);

INSERT INTO questions(question,option1,option2,option3,option4,answer)
VALUES
('Capital of India?','Delhi','Mumbai','Chennai','Kolkata','Delhi'),
('2 + 2 = ?','2','3','4','5','4'),
('Java is?','Language','Database','Browser','OS','Language');

CREATE TABLE results(
id INT PRIMARY KEY AUTO_INCREMENT,
username VARCHAR(50),
score INT,
quiz_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);