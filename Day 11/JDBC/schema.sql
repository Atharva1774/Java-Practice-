CREATE DATABASE IF NOT EXISTS academy_db;
USE academy_db;

CREATE TABLE IF NOT EXISTS courses (
    course_id   INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY,
    full_name  VARCHAR(100) NOT NULL,
    email      VARCHAR(100) NOT NULL UNIQUE,
    phone      VARCHAR(15)  NOT NULL,
    age        INT NOT NULL,
    course_id  INT NOT NULL,
    CONSTRAINT fk_student_course FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

INSERT IGNORE INTO courses (course_id, course_name) VALUES
    (1, 'Java Full Stack'),
    (2, 'Python'),
    (3, 'Data Science'),
    (4, 'Web Development');

-- Sample rows (optional)
INSERT IGNORE INTO students (student_id, full_name, email, phone, age, course_id) VALUES
    (101, 'Asha Verma', 'asha@academy.com', '9876543210', 20, 1),
    (102, 'Ravi Kumar', 'ravi@academy.com', '9123456780', 22, 2);

SELECT * FROM students;
