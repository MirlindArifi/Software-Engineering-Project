CREATE OR ALTER PROC dbo.usp_Enrollment_Create
    @studentId INT,
    @courseId INT,
    @semester NVARCHAR(20)
AS
BEGIN
    BEGIN TRY
        
        IF NOT EXISTS (SELECT 1 FROM dbo.Students WHERE Id = @studentId)
            THROW 50006, 'Validation Error: Student does not exist', 1;

        IF NOT EXISTS (SELECT 1 FROM dbo.Courses WHERE Id = @courseId)
            THROW 50007, 'Validation Error: Course does not exist', 1;
        
        IF EXISTS (SELECT 1 FROM dbo.Enrollments WHERE StudentId = @studentId AND CourseId = @courseId)
            THROW 50005, 'Student is already enrolled in this course', 1;

        INSERT INTO dbo.Enrollments (StudentId, CourseId, Semester)
        VALUES (@studentId, @courseId, @semester);
    END TRY
    BEGIN CATCH
        THROW;
    END CATCH;
END;
GO