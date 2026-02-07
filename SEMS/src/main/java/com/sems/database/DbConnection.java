package com.sems.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
  private static DbConnection instance;
  private Connection connection;

  private DbConnection() {
    try {
      String url = "yourDbConnectionUrl";
      String username = "yourUsername";
      String password = "yourPassword";
      connection = DriverManager.getConnection(url, username, password);
    } catch (SQLException e) {
      e.printStackTrace();
      throw new RuntimeException("Failed to connect to the database", e);
    }
  }

  public static synchronized DbConnection getInstance() {
    if (instance == null) {
      instance = new DbConnection();
    }
    return instance;
  }

  public Connection getConnection() {
    return connection;
  }
}