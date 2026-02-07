CREATE OR ALTER PROC dbo.usp_User_Register
    @username NVARCHAR(50),
    @password NVARCHAR(100),
    @role NVARCHAR(20) = 'Student'
AS
BEGIN
    SET NOCOUNT ON;
    BEGIN TRY
        
        IF EXISTS (SELECT 1 FROM dbo.Users WHERE Username = @username)
        BEGIN
            THROW 50001, 'Username is already taken. Please choose another.', 1;
        END

        INSERT INTO dbo.Users (Username, Password, Role)
        VALUES (@username, @password, @role);

        SELECT SCOPE_IDENTITY() AS NewUserId;

    END TRY
    BEGIN CATCH
        
        THROW;
    END CATCH
END;
GO