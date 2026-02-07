package com.sems.service;

import com.sems.dao.StudentDAO;
import com.sems.model.Student;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
  private StudentDAO studentDAO = new StudentDAO();

  public boolean createStudent(String firstName, String lastName, String email, int userId) {
    try {
      studentDAO.createStudent(firstName, lastName, email, userId);
      return true;
    } catch (SQLException e) {
      System.out.println("Error creating student: " + e.getMessage());
      return false;
    }
  }

  public List<Student> getAllStudents() {
    try {
      return studentDAO.getAllStudents();
    } catch (SQLException e) {
      System.out.println("Error getting students: " + e.getMessage());
      return new ArrayList<>();
    }
  }

  public Student getStudentById(int id) {
    try {
      return studentDAO.getStudentById(id);
    } catch (SQLException e) {
      System.out.println("Error getting student: " + e.getMessage());
      return null;
    }
  }

  public Student getStudentByUserId(int userId) {
    try {
      return studentDAO.getStudentByUserId(userId);
    } catch (SQLException e) {
      System.out.println("Error getting student: " + e.getMessage());
      return null;
    }
  }

  public boolean updateStudent(int id, String firstName, String lastName, String email) {
    try {
      studentDAO.updateStudent(id, firstName, lastName, email);
      return true;
    } catch (SQLException e) {
      System.out.println("Error updating student: " + e.getMessage());
      return false;
    }
  }

  public boolean deleteStudent(int id) {
    try {
      studentDAO.deleteStudent(id);
      return true;
    } catch (SQLException e) {
      System.out.println("Error deleting student: " + e.getMessage());
      return false;
    }
  }
}