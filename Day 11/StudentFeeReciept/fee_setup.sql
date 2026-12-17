USE academy_db;

-- Add a fee to each course (run this ALTER only once;
-- if you get "Duplicate column name 'course_fee'", skip it)
ALTER TABLE courses ADD COLUMN course_fee DECIMAL(10,2) NOT NULL DEFAULT 0;

UPDATE courses SET course_fee = 50000 WHERE course_name = 'Java Full Stack';
UPDATE courses SET course_fee = 40000 WHERE course_name = 'Python';
UPDATE courses SET course_fee = 60000 WHERE course_name = 'Data Science';

-- Payments table
DROP TABLE IF EXISTS fee_payments;
CREATE TABLE fee_payments (
    payment_id   INT AUTO_INCREMENT PRIMARY KEY,
    student_id   INT NOT NULL,
    amount       DECIMAL(10,2) NOT NULL CHECK (amount > 0),
    payment_date DATE NOT NULL,
    payment_mode VARCHAR(20) NOT NULL,
    CONSTRAINT fk_payment_student FOREIGN KEY (student_id) REFERENCES students(student_id)
);

-- Sample payments (student 5, Neha, intentionally has none)
INSERT INTO fee_payments (student_id, amount, payment_date, payment_mode) VALUES
    (1, 20000, '2026-10-01', 'UPI'),
    (1, 15000, '2026-11-01', 'Card'),
    (2, 40000, '2026-10-05', 'Cash'),
    (3, 10000, '2026-10-10', 'UPI'),
    (4, 30000, '2026-10-12', 'Card'),
    (4, 10000, '2026-11-12', 'Cash'),
    (6, 25000, '2026-10-20', 'UPI'),
    (6,  5000, '2026-11-20', 'Cash');

SELECT * FROM fee_payments;
