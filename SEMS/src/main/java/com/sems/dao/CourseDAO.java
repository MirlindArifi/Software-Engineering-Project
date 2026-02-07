package com.sems.dao;

import com.sems.database.DbConnection;
import com.sems.model.Course;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
  private final Connection connection;

  public CourseDAO() {
    this.connection = DbConnection.getInstance().getConnection();
  }

  public void createCourse(String courseCode, String courseName, int credits) throws SQLException {
    String sql = "{call dbo.usp_Course_Create(?, ?, ?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setString(1, courseCode);
      stmt.setString(2, courseName);
      stmt.setInt(3, credits);
      stmt.executeUpdate();
    }
  }

  public List<Course> getAllCourses() throws SQLException {
    List<Course> courses = new ArrayList<>();
    String sql = "{call dbo.usp_Course_GetAll()}";
    try (CallableStatement stmt = connection.prepareCall(sql);
         ResultSet rs = stmt.executeQuery()) {
      while (rs.next()) {
        Course course = new Course();
        course.setId(rs.getInt("Id"));
        course.setCourseCode(rs.getString("CourseCode"));
        course.setCourseName(rs.getString("CourseName"));
        course.setCredits(rs.getInt("Credits"));
        courses.add(course);
      }
    }
    return courses;
  }

  public Course getCourseById(int id) throws SQLException {
    String sql = "{call dbo.usp_Course_GetById(?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, id);
      try (ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
          Course course = new Course();
          course.setId(rs.getInt("Id"));
          course.setCourseCode(rs.getString("CourseCode"));
          course.setCourseName(rs.getString("CourseName"));
          course.setCredits(rs.getInt("Credits"));
          return course;
        }
      }
    }
    return null;
  }

  public void updateCourse(int id, String courseCode, String courseName, int credits) throws SQLException {
    String sql = "{call dbo.usp_Course_Update(?, ?, ?, ?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, id);
      stmt.setString(2, courseCode);
      stmt.setString(3, courseName);
      stmt.setInt(4, credits);
      stmt.executeUpdate();
    }
  }

  public void deleteCourse(int id) throws SQLException {
    String sql = "{call dbo.usp_Course_Delete(?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, id);
      stmt.executeUpdate();
    }
  }
}