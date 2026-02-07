CREATE OR ALTER PROC dbo.usp_Course_Update
    @id INT,
    @courseCode NVARCHAR(10) = NULL,
    @courseName NVARCHAR(200) = NULL,
    @credits INT = NULL
AS
BEGIN
    BEGIN TRY
        BEGIN TRAN;
        
        IF NOT EXISTS (SELECT 1 FROM dbo.Courses WHERE Id = @id)
            THROW 50006, 'Course not found', 1;

        UPDATE dbo.Courses
        SET CourseCode = COALESCE(@courseCode, CourseCode),
            CourseName = COALESCE(@courseName, CourseName),
            Credits = COALESCE(@credits, Credits)
        WHERE Id = @id;

        COMMIT;
    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0 ROLLBACK;
        THROW;
    END CATCH;
END;
GO