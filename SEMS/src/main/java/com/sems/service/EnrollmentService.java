package com.sems.service;

import com.sems.dao.EnrollmentDAO;
import com.sems.model.Enrollment;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
  private EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

  public boolean enrollStudent(int studentId, int courseId, String semester) {
    try {
      enrollmentDAO.createEnrollment(studentId, courseId, semester);
      return true;
    } catch (SQLException e) {
      System.out.println("Enrollment failed: " + e.getMessage());
      return false;
    }
  }

  public List<Enrollment> getEnrollmentsByStudentId(int studentId) {
    try {
      return enrollmentDAO.getEnrollmentsByStudentId(studentId);
    } catch (SQLException e) {
      System.out.println("Error getting enrollments: " + e.getMessage());
      return new ArrayList<>();
    }
  }

  public List<Enrollment> getAllEnrollments() {
    try {
      return enrollmentDAO.getAllEnrollments();
    } catch (SQLException e) {
      System.out.println("Error getting all enrollments: " + e.getMessage());
      return new ArrayList<>();
    }
  }

  public boolean updateGrade(int enrollmentId, double grade) {
    try {
      enrollmentDAO.updateGrade(enrollmentId, grade);
      return true;
    } catch (SQLException e) {
      System.out.println("Error updating grade: " + e.getMessage());
      return false;
    }
  }

  public boolean deleteEnrollment(int id) {
    try {
      enrollmentDAO.deleteEnrollment(id);
      return true;
    } catch (SQLException e) {
      System.out.println("Error deleting enrollment: " + e.getMessage());
      return false;
    }
  }
}