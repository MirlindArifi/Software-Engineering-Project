CREATE OR ALTER PROC dbo.usp_Enrollment_UpdateGrade
    @enrollmentId INT,
    @grade DECIMAL(3,2)
AS
BEGIN
    BEGIN TRY
        BEGIN TRAN;

        IF NOT EXISTS (SELECT 1 FROM dbo.Enrollments WHERE Id = @enrollmentId)
            THROW 50010, 'Enrollment record not found', 1;

        UPDATE dbo.Enrollments
        SET Grade = @grade
        WHERE Id = @enrollmentId;

        COMMIT;
    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0 ROLLBACK;
        THROW;
    END CATCH;
END;
GO