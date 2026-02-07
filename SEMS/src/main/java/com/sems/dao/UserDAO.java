package com.sems.dao;

import com.sems.database.DbConnection;
import com.sems.model.User;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
  private final Connection connection;

  public UserDAO() {
    this.connection = DbConnection.getInstance().getConnection();
  }

  public User login(String username, String password) throws SQLException {
    String sql = "{call dbo.usp_User_Login(?, ?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setString(1, username);
      stmt.setString(2, password);

      try (ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
          User user = new User();
          user.setId(rs.getInt("Id"));
          user.setUsername(rs.getString("Username"));
          user.setRole(rs.getString("Role"));
          return user;
        }
      }
    }
    return null;
  }

  public int register(String username, String password, String role) throws SQLException {
    String sql = "{call dbo.usp_User_Register(?, ?, ?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setString(1, username);
      stmt.setString(2, password);
      stmt.setString(3, role);
      try (ResultSet rs = stmt.executeQuery()) {
        if (rs.next()) {
          return rs.getInt("NewUserId");
        }
      }
    }
    return -1;
  }

  public List<User> getAllUsers() throws SQLException {
    List<User> users = new ArrayList<>();
    String sql = "{call dbo.usp_User_GetAll()}";
    try (CallableStatement stmt = connection.prepareCall(sql);
         ResultSet rs = stmt.executeQuery()) {
      while (rs.next()) {
        User user = new User();
        user.setId(rs.getInt("Id"));
        user.setUsername(rs.getString("Username"));
        user.setRole(rs.getString("Role"));
        users.add(user);
      }
    }
    return users;
  }

  public void updateUser(int id, String password, String role) throws SQLException {
    String sql = "{call dbo.usp_User_Update(?, ?, ?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, id);
      stmt.setString(2, password);
      stmt.setString(3, role);
      stmt.executeUpdate();
    }
  }

  public void deleteUser(int id) throws SQLException {
    String sql = "{call dbo.usp_User_Delete(?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
      stmt.setInt(1, id);
      stmt.executeUpdate();
    }
  }
}