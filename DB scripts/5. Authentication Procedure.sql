CREATE OR ALTER PROC dbo.usp_User_Login
    @username NVARCHAR(50),
    @password NVARCHAR(100)
AS
BEGIN
    SELECT Id, Username, Role 
    FROM dbo.Users 
    WHERE Username = @username AND Password = @password;
END;
GO