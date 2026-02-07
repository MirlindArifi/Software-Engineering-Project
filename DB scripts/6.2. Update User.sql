CREATE OR ALTER PROC dbo.usp_User_Update
    @id INT,
    @password NVARCHAR(100) = NULL,
    @role NVARCHAR(20) = NULL
AS
BEGIN
    BEGIN TRY
        BEGIN TRAN;
        IF NOT EXISTS (SELECT 1 FROM dbo.Users WHERE Id = @id)
            THROW 50014, 'User not found', 1;
        UPDATE dbo.Users
        SET Password = COALESCE(@password, Password),
            Role = COALESCE(@role, Role)
        WHERE Id = @id;
        COMMIT;
    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0 ROLLBACK;
        THROW;
    END CATCH;
END;
GO