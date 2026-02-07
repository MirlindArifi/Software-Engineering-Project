package com.sems.dao;

import com.sems.database.DbConnection;
import com.sems.model.Student;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
  private final Connection connection;

  public StudentDAO() {
    this.connection = DbConnection.getInstance().getConnection();
  }

  public void createStudent(String firstName, String lastName, String email, int userId) throws SQLException {
    String sql = "{call dbo.usp_Student_Create(?, ?, ?, ?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setString(1, firstName);
      stmt.setString(2, lastName);
      stmt.setString(3, email);
      stmt.setInt(4, userId);
      stmt.executeUpdate();
    }
  }

  public List<Student> getAllStudents() throws SQLException {
    List<Student> students = new ArrayList<>();
    String sql = "{call dbo.usp_Student_GetAll()}";
    try (CallableStatement stmt = connection.prepareCall(sql);
         ResultSet rs = stmt.executeQuery()) {
      while (rs.next()) {
        Student student = new Student();
        student.setId(rs.getInt("Id"));
        student.setFirstName(rs.getString("FirstName"));
        student.setLastName(rs.getString("LastName"));
        student.setEmail(rs.getString("Email"));
        Timestamp ts = rs.getTimestamp("EnrollmentDate");
        if (ts != null) student.setEnrollmentDate(ts.toLocalDateTime());
        students.add(student);
      }
    }
    return students;
  }

  public void updateStudent(int id, String firstName, String lastName, String email) throws SQLException {
    String sql = "{call dbo.usp_Student_Update(?, ?, ?, ?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, id);
      stmt.setString(2, firstName);
      stmt.setString(3, lastName);
      stmt.setString(4, email);
      stmt.executeUpdate();
    }
  }

  public void deleteStudent(int id) throws SQLException {
    String sql = "{call dbo.usp_Student_Delete(?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, id);
      stmt.executeUpdate();
    }
  }

  public Student getStudentById(int id) throws SQLException {
    String sql = "{call dbo.usp_Student_GetById(?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, id);
      try (ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
          Student student = new Student();
          student.setId(rs.getInt("Id"));
          student.setFirstName(rs.getString("FirstName"));
          student.setLastName(rs.getString("LastName"));
          student.setEmail(rs.getString("Email"));
          Timestamp ts = rs.getTimestamp("EnrollmentDate");
          if (ts != null) student.setEnrollmentDate(ts.toLocalDateTime());
          student.setUserId(rs.getInt("UserId"));
          return student;
        }
      }
    }
    return null;
  }

  public Student getStudentByUserId(int userId) throws SQLException {
    String sql = "{call dbo.usp_Student_GetByUserId(?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, userId);
      try (ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
          Student student = new Student();
          student.setId(rs.getInt("Id"));
          student.setFirstName(rs.getString("FirstName"));
          student.setLastName(rs.getString("LastName"));
          student.setEmail(rs.getString("Email"));
          Timestamp ts = rs.getTimestamp("EnrollmentDate");
          if (ts != null) student.setEnrollmentDate(ts.toLocalDateTime());
          student.setUserId(rs.getInt("UserId"));
          return student;
        }
      }
    }
    return null;
  }
}