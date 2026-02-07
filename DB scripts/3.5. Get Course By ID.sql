CREATE OR ALTER PROC dbo.usp_Course_GetById 
    @id INT
AS
BEGIN
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM dbo.Courses WHERE Id = @id)
            THROW 50009, 'Course not found', 1;

        SELECT Id, CourseCode, CourseName, Credits 
        FROM dbo.Courses
        WHERE Id = @id;
    END TRY
    BEGIN CATCH
        THROW;
    END CATCH;
END;
GO