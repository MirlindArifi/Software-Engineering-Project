package com.sems.dao;

import com.sems.database.DbConnection;
import com.sems.model.Enrollment;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {
  private final Connection connection;

  public EnrollmentDAO() {
    this.connection = DbConnection.getInstance().getConnection();
  }

  public void createEnrollment(int studentId, int courseId, String semester) throws SQLException {
    String sql = "{call dbo.usp_Enrollment_Create(?, ?, ?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, studentId);
      stmt.setInt(2, courseId);
      stmt.setString(3, semester);
      stmt.executeUpdate();
    }
  }

  public List<Enrollment> getEnrollmentsByStudentId(int studentId) throws SQLException {
    List<Enrollment> enrollments = new ArrayList<>();
    String sql = "{call dbo.usp_Enrollment_GetByStudentId(?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, studentId);
      try (ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
          Enrollment enrollment = new Enrollment();
          enrollment.setId(rs.getInt("Id"));
          enrollment.setSemester(rs.getString("Semester"));
          enrollment.setGrade(rs.getDouble("Grade"));
          enrollment.setEnrollmentStatus(rs.getBoolean("EnrollmentStatus"));
          enrollment.setCourseCode(rs.getString("CourseCode"));
          enrollment.setCourseName(rs.getString("CourseName"));
          enrollments.add(enrollment);
        }
      }
    }
    return enrollments;
  }

  public List<Enrollment> getAllEnrollments() throws SQLException {
    List<Enrollment> enrollments = new ArrayList<>();
    String sql = "{call dbo.usp_Enrollment_GetAll()}";
    try (CallableStatement stmt = connection.prepareCall(sql);
         ResultSet rs = stmt.executeQuery()) {
      while (rs.next()) {
        Enrollment enrollment = new Enrollment();
        enrollment.setId(rs.getInt("Id"));
        enrollment.setGrade(rs.getDouble("Grade"));
        enrollment.setSemester(rs.getString("Semester"));
        enrollment.setEnrollmentStatus(rs.getBoolean("EnrollmentStatus"));
        enrollment.setCourseCode(rs.getString("CourseCode")); // Assuming proc returns it
        enrollment.setCourseName(rs.getString("CourseName"));
        // Add student name from rs if proc includes it (e.g., StudentName)
        enrollments.add(enrollment);
      }
    }
    return enrollments;
  }

  public void updateGrade(int enrollmentId, double grade) throws SQLException {
    String sql = "{call dbo.usp_Enrollment_UpdateGrade(?, ?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, enrollmentId);
      stmt.setDouble(2, grade);
      stmt.executeUpdate();
    }
  }

  public void deleteEnrollment(int id) throws SQLException {
    String sql = "{call dbo.usp_Enrollment_Delete(?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, id);
      stmt.executeUpdate();
    }
  }
}