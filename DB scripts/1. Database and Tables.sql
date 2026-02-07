-- 1. Create SEMSDB and tables.sql
-- CREATE DATABASE SEMSDB;
-- GO
-- USE SEMSDB;

--------------------------------------------------------------------------
CREATE TABLE dbo.Users (
    Id INT IDENTITY(1,1) PRIMARY KEY,
    Username NVARCHAR(50) NOT NULL UNIQUE,
    Password NVARCHAR(100) NOT NULL,
    Role NVARCHAR(20) NOT NULL DEFAULT('Student')
);

--------------------------------------------------------------------------
CREATE TABLE dbo.Students (
    Id INT IDENTITY(1,1) PRIMARY KEY,
    FirstName NVARCHAR(100) NOT NULL,
    LastName NVARCHAR(100) NOT NULL,
    Email NVARCHAR(100) NOT NULL UNIQUE,
    EnrollmentDate DATETIME NOT NULL DEFAULT(GETDATE()),
    UserId INT UNIQUE FOREIGN KEY REFERENCES dbo.Users(Id)
);

--------------------------------------------------------------------------
CREATE TABLE dbo.Courses (
    Id INT IDENTITY(1,1) PRIMARY KEY,
    CourseCode NVARCHAR(10) NOT NULL UNIQUE,
    CourseName NVARCHAR(200) NOT NULL,
    Credits INT NOT NULL CHECK (Credits > 0)
);

--------------------------------------------------------------------------
CREATE TABLE dbo.Enrollments (
    Id INT IDENTITY(1,1) PRIMARY KEY,
    StudentId INT NOT NULL FOREIGN KEY REFERENCES dbo.Students(Id),
    CourseId INT NOT NULL FOREIGN KEY REFERENCES dbo.Courses(Id),
    Grade DECIMAL(3,2) NULL,
    Semester NVARCHAR(20) NOT NULL,
    EnrollmentStatus BIT NOT NULL DEFAULT(1)
);