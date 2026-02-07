package com.sems.service;

import com.sems.dao.UserDAO;
import com.sems.model.User;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserService {
  private UserDAO userDAO = new UserDAO();

  public User login(String username, String password) {
    try {
      return userDAO.login(username, password);
    } catch (SQLException e) {
      System.out.println("Login failed: " + e.getMessage());
      return null;
    }
  }

  public int register(String username, String password, String role) {
    try {
      return userDAO.register(username, password, role);
    } catch (SQLException e) {
      System.out.println("Registration failed: " + e.getMessage());
      return -1;
    }
  }

  public List<User> getAllUsers() {
    try {
      return userDAO.getAllUsers();
    } catch (SQLException e) {
      System.out.println("Error getting users: " + e.getMessage());
      return new ArrayList<>();
    }
  }

  public boolean updateUser(int id, String password, String role) {
    try {
      userDAO.updateUser(id, password, role);
      return true;
    } catch (SQLException e) {
      System.out.println("Error updating user: " + e.getMessage());
      return false;
    }
  }

  public boolean deleteUser(int id) {
    try {
      userDAO.deleteUser(id);
      return true;
    } catch (SQLException e) {
      System.out.println("Error deleting user: " + e.getMessage());
      return false;
    }
  }
}