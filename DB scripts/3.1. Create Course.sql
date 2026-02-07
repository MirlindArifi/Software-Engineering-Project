CREATE OR ALTER PROC dbo.usp_Course_Create
    @courseCode NVARCHAR(10),
    @courseName NVARCHAR(200),
    @credits INT
AS
BEGIN
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM dbo.Courses WHERE CourseCode = @courseCode)
            THROW 50004, 'Course code already exists', 1;

        INSERT INTO dbo.Courses (CourseCode, CourseName, Credits)
        VALUES (@courseCode, @courseName, @credits);
    END TRY
    BEGIN CATCH
        THROW;
    END CATCH;
END;
GO