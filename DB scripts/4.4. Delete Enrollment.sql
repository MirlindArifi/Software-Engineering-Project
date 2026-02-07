CREATE OR ALTER PROC dbo.usp_Enrollment_Delete
    @id INT
AS
BEGIN
    BEGIN TRY
        BEGIN TRAN;

        IF NOT EXISTS (SELECT 1 FROM dbo.Enrollments WHERE Id = @id)
            THROW 50012, 'Enrollment record does not exist', 1;

        DELETE FROM dbo.Enrollments WHERE Id = @id;

        COMMIT;
    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0 ROLLBACK;
        THROW;
    END CATCH;
END;
GO