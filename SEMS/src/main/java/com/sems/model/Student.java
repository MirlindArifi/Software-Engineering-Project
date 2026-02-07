package com.sems.model;

import java.time.LocalDateTime;

public class Student {
  private int id;
  private String firstName;
  private String lastName;
  private String email;
  private LocalDateTime enrollmentDate;
  private int userId;

  public Student() {}

  public Student(int id, String firstName, String lastName, String email,
                 LocalDateTime enrollmentDate, int userId) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.enrollmentDate = enrollmentDate;
    this.userId = userId;
  }

  // Getters and setters
  public int getId() { return id; }
  public void setId(int id) { this.id = id; }

  public String getFirstName() { return firstName; }
  public void setFirstName(String firstName) { this.firstName = firstName; }

  public String getLastName() { return lastName; }
  public void setLastName(String lastName) { this.lastName = lastName; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public LocalDateTime getEnrollmentDate() { return enrollmentDate; }
  public void setEnrollmentDate(LocalDateTime enrollmentDate) {
    this.enrollmentDate = enrollmentDate;
  }

  public int getUserId() { return userId; }
  public void setUserId(int userId) { this.userId = userId; }
}