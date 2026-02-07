CREATE OR ALTER PROC dbo.usp_Student_Create
    @firstName NVARCHAR(100),
    @lastName NVARCHAR(100),
    @email NVARCHAR(100),
    @userId INT
AS
BEGIN
    BEGIN TRY
        IF EXISTS (SELECT 1 FROM dbo.Students WHERE Email = @email)
            THROW 50001, 'A student with this email already exists', 1;

        INSERT INTO dbo.Students (FirstName, LastName, Email, UserId)
        VALUES (@firstName, @lastName, @email, @userId);
    END TRY
    BEGIN CATCH
        THROW;
    END CATCH;
END;