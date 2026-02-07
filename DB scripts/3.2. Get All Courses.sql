CREATE OR ALTER PROC dbo.usp_Course_GetAll
AS
BEGIN
    SELECT Id, CourseCode, CourseName, Credits FROM dbo.Courses;
END;
GO