CREATE OR ALTER PROC dbo.usp_User_GetAll
AS
BEGIN
    SELECT Id, Username, Role FROM dbo.Users;
END;
GO