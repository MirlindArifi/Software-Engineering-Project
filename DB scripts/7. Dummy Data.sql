USE SEMSDB;
GO

INSERT INTO dbo.Users (Username, Password, Role)
VALUES 
('admin_main', 'Admin123!', 'Admin'),
('jdoe88', 'studentPass1', 'Student'),
('asmith99', 'studentPass2', 'Student');

INSERT INTO dbo.Students (FirstName, LastName, Email, UserId)
VALUES 
('John', 'Doe', 'john.doe@university.edu', (SELECT Id FROM dbo.Users WHERE Username = 'jdoe88')),
('Alice', 'Smith', 'alice.smith@university.edu', (SELECT Id FROM dbo.Users WHERE Username = 'asmith99'));

INSERT INTO dbo.Courses (CourseCode, CourseName, Credits)
VALUES 
('CS101', 'Introduction to Computer Science', 3),
('MATH202', 'Calculus II', 4),
('ENG110', 'Technical Writing', 3),
('DB305', 'Database Management Systems', 3),
('SE401', 'Software Engineering Principles', 4);

SELECT 'Users' as TableName, * FROM dbo.Users;
SELECT 'Students' as TableName, * FROM dbo.Students;
SELECT 'Courses' as TableName, * FROM dbo.Courses;