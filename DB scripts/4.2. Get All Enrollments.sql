CREATE OR ALTER PROC dbo.usp_Enrollment_GetAll
AS
BEGIN
    SELECT 
        e.Id,
        s.FirstName + ' ' + s.LastName AS StudentName,
        s.EnrollmentDate AS StudentJoinDate,
        c.CourseName,
        c.CourseCode,
        e.Semester,
        e.Grade,
        e.EnrollmentStatus
    FROM dbo.Enrollments e
    JOIN dbo.Students s ON e.StudentId = s.Id
    JOIN dbo.Courses c ON e.CourseId = c.Id;
END;
GO