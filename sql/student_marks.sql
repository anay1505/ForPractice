-- Practice project: Student Marks (MySQL)
CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    branch VARCHAR(20) NOT NULL
);

CREATE TABLE marks (
    student_id INT,
    subject VARCHAR(30),
    score INT,
    PRIMARY KEY (student_id, subject),
    FOREIGN KEY (student_id) REFERENCES students(id)
);

INSERT INTO students VALUES (1,'Aman','CSE'), (2,'Priya','IT'), (3,'Rahul','CSE');
INSERT INTO marks VALUES (1,'Java',78), (1,'SQL',85), (2,'Java',91), (3,'SQL',66);

-- 1. All CSE students
SELECT * FROM students WHERE branch = 'CSE';

-- 2. Average score of each student
SELECT s.name, AVG(m.score) AS average
FROM students s
JOIN marks m ON s.id = m.student_id
GROUP BY s.id, s.name
ORDER BY average DESC;

-- 3. Scores above 80
SELECT s.name, m.subject, m.score
FROM students s
JOIN marks m ON s.id = m.student_id
WHERE m.score > 80;

-- 4. Highest score in each subject
SELECT subject, MAX(score) AS highest
FROM marks
GROUP BY subject;
