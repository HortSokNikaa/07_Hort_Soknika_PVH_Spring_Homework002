INSERT INTO instructors (instructor_id, instructor_name, email)
VALUES
    (2, 'nika', 'nika@gmail.com'),
    (3, 'Mina', 'mina@gmail.com'),
    (1, 'John Smith', 'john.smith@gmail.com'),
    (4, 'Emma Davis', 'emma.davis@gmail.com'),
    (5, 'David Wilson', 'david.wilson@gmail.com'),
    (7, 'Dara', 'Dara@gmail.com');

INSERT INTO courses (course_id, course_name, description, instructor_id)
VALUES
    (1, 'Java Programming', 'Learn basic to advanced Java programming concepts', 1),
    (3, 'Web Development', 'HTML, CSS, JavaScript and modern web frameworks', 3),
    (4, 'Data Structures', 'Learn data structures and algorithms', 4),
    (5, 'Spring Boot', 'Build backend applications with Spring Boot', 5);

INSERT INTO student_course (student_id, course_id)
VALUES
    (1, 1),
    (2, 3),
    (3, 4),
    (4, 5);

INSERT INTO students (student_id, student_name, email, phone_number)
VALUES
    (1, 'Sok Dara', 'sok.dara@gmail.com', '012345678'),
    (2, 'Chantha Ly', 'chantha.ly@gmail.com', '098765432'),
    (3, 'Vannak Kim', 'vannak.kim@gmail.com', '011223344'),
    (4, 'Srey Pov', 'sreypov@gmail.com', '099887766'),
    (5, 'Piseth Heng', 'piseth.heng@gmail.com', '010112233');