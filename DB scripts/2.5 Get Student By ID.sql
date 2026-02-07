CREATE OR ALTER PROC dbo.usp_Student_GetById @id INT
AS
BEGIN
    SELECT Id, FirstName, LastName, Email, EnrollmentDate, UserId 
    FROM dbo.Students WHERE Id = @id;
END;
GO

CREATE OR ALTER PROC dbo.usp_Student_GetByUserId @userId INT
AS
BEGIN
    SELECT Id, FirstName, LastName, Email, EnrollmentDate, UserId 
    FROM dbo.Students WHERE UserId = @userId;
END;
GO