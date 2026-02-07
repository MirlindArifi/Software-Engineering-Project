package com.sems.model;

public class Enrollment {
  private int id;
  private int studentId;
  private int courseId;
  private Double grade;
  private String semester;
  private boolean enrollmentStatus;
  private String courseCode;
  private String courseName;

  public Enrollment() {}

  public Enrollment(int id, int studentId, int courseId, Double grade,
                    String semester, boolean enrollmentStatus) {
    this.id = id;
    this.studentId = studentId;
    this.courseId = courseId;
    this.grade = grade;
    this.semester = semester;
    this.enrollmentStatus = enrollmentStatus;
  }

  // Getters and setters
  public int getId() { return id; }
  public void setId(int id) { this.id = id; }

  public int getStudentId() { return studentId; }
  public void setStudentId(int studentId) { this.studentId = studentId; }

  public int getCourseId() { return courseId; }
  public void setCourseId(int courseId) { this.courseId = courseId; }

  public Double getGrade() { return grade; }
  public void setGrade(Double grade) { this.grade = grade; }

  public String getSemester() { return semester; }
  public void setSemester(String semester) { this.semester = semester; }

  public boolean isEnrollmentStatus() { return enrollmentStatus; }
  public void setEnrollmentStatus(boolean enrollmentStatus) {
    this.enrollmentStatus = enrollmentStatus;
  }

  public String getCourseCode() { return courseCode; }
  public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

  public String getCourseName() { return courseName; }
  public void setCourseName(String courseName) { this.courseName = courseName; }
}