CREATE OR ALTER PROC dbo.usp_Student_Delete @id INT
AS
BEGIN
    BEGIN TRAN;
    BEGIN TRY

        IF NOT EXISTS (SELECT 1 FROM dbo.Students WHERE Id = @id)
            THROW 50003, 'Student record not found', 1;

        IF EXISTS (SELECT 1 FROM dbo.Enrollments WHERE StudentId = @id)
            THROW 50013, 'Cannot delete student: They are currently enrolled in courses', 1;

        DELETE FROM dbo.Students WHERE Id = @id;

        COMMIT;
    END TRY
    BEGIN CATCH
        ROLLBACK;
        THROW;
    END CATCH;
END;
GO