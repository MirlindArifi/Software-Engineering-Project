CREATE OR ALTER PROC dbo.usp_Student_GetAll
AS
BEGIN
    SELECT Id, FirstName, LastName, Email, EnrollmentDate 
    FROM dbo.Students;
END;