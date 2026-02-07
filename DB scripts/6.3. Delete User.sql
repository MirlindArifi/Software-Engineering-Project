CREATE OR ALTER PROC dbo.usp_User_Delete @id INT
AS
BEGIN
    BEGIN TRY
        BEGIN TRAN;
        IF NOT EXISTS (SELECT 1 FROM dbo.Users WHERE Id = @id)
            THROW 50015, 'User not found', 1;
        IF EXISTS (SELECT 1 FROM dbo.Students WHERE UserId = @id)
            THROW 50016, 'Cannot delete user: Linked to a student record', 1;
        DELETE FROM dbo.Users WHERE Id = @id;
        COMMIT;
    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0 ROLLBACK;
        THROW;
    END CATCH;
END;
GO