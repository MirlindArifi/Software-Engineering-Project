CREATE OR ALTER PROC dbo.usp_Course_Delete 
    @id INT
AS
BEGIN
    BEGIN TRY
        BEGIN TRAN;

        IF NOT EXISTS (SELECT 1 FROM dbo.Courses WHERE Id = @id)
            THROW 50007, 'Course does not exist', 1;

        IF EXISTS (SELECT 1 FROM dbo.Enrollments WHERE CourseId = @id)
            THROW 50008, 'Cannot delete course: Students are currently enrolled', 1;

        DELETE FROM dbo.Courses WHERE Id = @id;

        COMMIT;
    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0 ROLLBACK;
        THROW;
    END CATCH;
END;
GO