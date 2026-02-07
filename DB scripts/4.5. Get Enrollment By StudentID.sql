CREATE OR ALTER PROC dbo.usp_Enrollment_GetByStudentId @studentId INT
AS
BEGIN
    SELECT 
        e.Id,
        c.CourseCode,
        c.CourseName,
        e.Semester,
        e.Grade,
        e.EnrollmentStatus
    FROM dbo.Enrollments e
    JOIN dbo.Courses c ON e.CourseId = c.Id
    WHERE e.StudentId = @studentId;
END;
GO