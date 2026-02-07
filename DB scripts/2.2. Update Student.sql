CREATE OR ALTER PROC dbo.usp_Student_Update
    @id INT,
    @firstName NVARCHAR(100) = NULL,
    @lastName NVARCHAR(100) = NULL,
    @email NVARCHAR(100) = NULL
AS
BEGIN
    BEGIN TRAN;
    BEGIN TRY
        IF NOT EXISTS (SELECT 1 FROM dbo.Students WHERE Id = @id)
            THROW 50002, 'Student does not exist', 1;

        UPDATE dbo.Students
        SET FirstName = COALESCE(@firstName, FirstName),
            LastName = COALESCE(@lastName, LastName),
            Email = COALESCE(@email, Email)
        WHERE Id = @id;

        COMMIT;
    END TRY
    BEGIN CATCH
        ROLLBACK;
        THROW;
    END CATCH;
END;