package com.sems.service;

import com.sems.dao.CourseDAO;
import com.sems.model.Course;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CourseService {
  private CourseDAO courseDAO = new CourseDAO();

  public boolean createCourse(String courseCode, String courseName, int credits) {
    try {
      courseDAO.createCourse(courseCode, courseName, credits);
      return true;
    } catch (SQLException e) {
      System.out.println("Error creating course: " + e.getMessage());
      return false;
    }
  }

  public List<Course> getAllCourses() {
    try {
      return courseDAO.getAllCourses();
    } catch (SQLException e) {
      System.out.println("Error getting courses: " + e.getMessage());
      return new ArrayList<>();
    }
  }

  public Course getCourseById(int id) {
    try {
      return courseDAO.getCourseById(id);
    } catch (SQLException e) {
      System.out.println("Error getting course: " + e.getMessage());
      return null;
    }
  }

  public boolean updateCourse(int id, String courseCode, String courseName, int credits) {
    try {
      courseDAO.updateCourse(id, courseCode, courseName, credits);
      return true;
    } catch (SQLException e) {
      System.out.println("Error updating course: " + e.getMessage());
      return false;
    }
  }

  public boolean deleteCourse(int id) {
    try {
      courseDAO.deleteCourse(id);
      return true;
    } catch (SQLException e) {
      System.out.println("Error deleting course: " + e.getMessage());
      return false;
    }
  }
}