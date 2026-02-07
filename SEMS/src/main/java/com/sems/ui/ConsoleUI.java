package com.sems.ui;

import com.sems.model.Course;
import com.sems.model.Enrollment;
import com.sems.model.Student;
import com.sems.model.User;
import com.sems.service.CourseService;
import com.sems.service.EnrollmentService;
import com.sems.service.StudentService;
import com.sems.service.UserService;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
  private final UserService userService = new UserService();
  private final StudentService studentService = new StudentService();
  private final CourseService courseService = new CourseService();
  private final EnrollmentService enrollmentService = new EnrollmentService();
  private final Scanner scanner = new Scanner(System.in);

  public void start() {
    System.out.println("Student Enrollment Management System");
    System.out.println("-----------------------------------");

    User user = null;
    while (user == null) {
      System.out.print("Username: ");
      String username = scanner.nextLine();
      System.out.print("Password: ");
      String password = scanner.nextLine();

      user = userService.login(username, password);
      if (user != null) {
        System.out.println("Login successful! Welcome, " + user.getUsername());
      } else {
        System.out.println("Invalid credentials. Please try again.");
      }
    }

    if ("Admin".equalsIgnoreCase(user.getRole())) {
      showAdminMenu();
    } else {
      showStudentMenu(user);
    }
  }

  private void showAdminMenu() {
    while (true) {
      System.out.println("\nAdmin Menu");
      System.out.println("1. Manage Users");
      System.out.println("2. Manage Students");
      System.out.println("3. Manage Courses");
      System.out.println("4. Manage Enrollments");
      System.out.println("5. Logout");
      System.out.print("Select option: ");

      int choice = getIntInput();
      switch (choice) {
        case 1:
          manageUsers();
          break;
        case 2:
          manageStudents();
          break;
        case 3:
          manageCourses();
          break;
        case 4:
          manageEnrollments();
          break;
        case 5:
          System.out.println("Logging out...");
          return;
        default:
          System.out.println("Invalid option!");
      }
    }
  }

  private void manageUsers() {
    while (true) {
      System.out.println("\nManage Users");
      System.out.println("1. List Users");
      System.out.println("2. Add User");
      System.out.println("3. Update User");
      System.out.println("4. Delete User");
      System.out.println("5. Back");
      System.out.print("Select option: ");

      int choice = getIntInput();
      switch (choice) {
        case 1:
          listUsers();
          break;
        case 2:
          addUser();
          break;
        case 3:
          updateUser();
          break;
        case 4:
          deleteUser();
          break;
        case 5:
          return;
        default:
          System.out.println("Invalid option!");
      }
    }
  }

  private void listUsers() {
    List<User> users = userService.getAllUsers();
    if (users.isEmpty()) {
      System.out.println("No users found.");
      return;
    }
    System.out.printf("%-5s %-20s %-10s%n", "ID", "Username", "Role");
    for (User u : users) {
      System.out.printf("%-5d %-20s %-10s%n", u.getId(), u.getUsername(), u.getRole());
    }
  }

  private void addUser() {
    System.out.print("Enter username: ");
    String username = scanner.nextLine();
    System.out.print("Enter password: ");
    String password = scanner.nextLine();
    System.out.print("Enter role (Admin/Student): ");
    String role = scanner.nextLine();
    int userId = userService.register(username, password, role);
    if (userId != -1) {
      System.out.println("User added successfully with ID: " + userId);
      if ("Student".equalsIgnoreCase(role)) {
        System.out.print("Link to student record? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
          System.out.print("Enter first name: ");
          String firstName = scanner.nextLine();
          System.out.print("Enter last name: ");
          String lastName = scanner.nextLine();
          System.out.print("Enter email: ");
          String email = scanner.nextLine();
          studentService.createStudent(firstName, lastName, email, userId);
        }
      }
    }
  }

  private void updateUser() {
    System.out.print("Enter user ID: ");
    int id = getIntInput();
    System.out.print("New password (enter to keep): ");
    String password = scanner.nextLine();
    if (password.isEmpty()) password = null;
    System.out.print("New role (Admin/Student, enter to keep): ");
    String role = scanner.nextLine();
    if (role.isEmpty()) role = null;
    if (userService.updateUser(id, password, role)) {
      System.out.println("User updated successfully.");
    }
  }

  private void deleteUser() {
    System.out.print("Enter user ID: ");
    int id = getIntInput();
    if (userService.deleteUser(id)) {
      System.out.println("User deleted successfully.");
    }
  }

  private void manageStudents() {
    while (true) {
      System.out.println("\nManage Students");
      System.out.println("1. List Students");
      System.out.println("2. Add Student");
      System.out.println("3. Update Student");
      System.out.println("4. Delete Student");
      System.out.println("5. Back");
      System.out.print("Select option: ");

      int choice = getIntInput();
      switch (choice) {
        case 1:
          listStudents();
          break;
        case 2:
          addStudent();
          break;
        case 3:
          updateStudent();
          break;
        case 4:
          deleteStudent();
          break;
        case 5:
          return;
        default:
          System.out.println("Invalid option!");
      }
    }
  }

  private void listStudents() {
    List<Student> students = studentService.getAllStudents();
    if (students.isEmpty()) {
      System.out.println("No students found.");
      return;
    }
    System.out.printf("%-5s %-20s %-20s %-30s%n", "ID", "First Name", "Last Name", "Email");
    for (Student s : students) {
      System.out.printf("%-5d %-20s %-20s %-30s%n", s.getId(), s.getFirstName(), s.getLastName(), s.getEmail());
    }
  }

  private void addStudent() {
    System.out.print("Enter username: ");
    String username = scanner.nextLine();
    System.out.print("Enter password: ");
    String password = scanner.nextLine();
    int userId = userService.register(username, password, "Student");
    if (userId == -1) {
      System.out.println("Failed to create user.");
      return;
    }
    System.out.print("Enter first name: ");
    String firstName = scanner.nextLine();
    System.out.print("Enter last name: ");
    String lastName = scanner.nextLine();
    System.out.print("Enter email: ");
    String email = scanner.nextLine();
    if (studentService.createStudent(firstName, lastName, email, userId)) {
      System.out.println("Student added successfully.");
    }
  }

  private void updateStudent() {
    System.out.print("Enter student ID: ");
    int id = getIntInput();
    Student student = studentService.getStudentById(id);
    if (student == null) {
      System.out.println("Student not found.");
      return;
    }
    System.out.println("Current: " + student.getFirstName() + " " + student.getLastName() + ", " + student.getEmail());
    System.out.print("New first name (enter to keep): ");
    String firstName = scanner.nextLine();
    if (firstName.isEmpty()) firstName = student.getFirstName();
    System.out.print("New last name (enter to keep): ");
    String lastName = scanner.nextLine();
    if (lastName.isEmpty()) lastName = student.getLastName();
    System.out.print("New email (enter to keep): ");
    String email = scanner.nextLine();
    if (email.isEmpty()) email = student.getEmail();
    if (studentService.updateStudent(id, firstName, lastName, email)) {
      System.out.println("Student updated successfully.");
    }
  }

  private void deleteStudent() {
    System.out.print("Enter student ID: ");
    int id = getIntInput();
    if (studentService.deleteStudent(id)) {
      System.out.println("Student deleted successfully.");
    }
  }

  private void manageCourses() {
    while (true) {
      System.out.println("\nManage Courses");
      System.out.println("1. List Courses");
      System.out.println("2. Add Course");
      System.out.println("3. Update Course");
      System.out.println("4. Delete Course");
      System.out.println("5. Back");
      System.out.print("Select option: ");

      int choice = getIntInput();
      switch (choice) {
        case 1:
          listCourses();
          break;
        case 2:
          addCourse();
          break;
        case 3:
          updateCourse();
          break;
        case 4:
          deleteCourse();
          break;
        case 5:
          return;
        default:
          System.out.println("Invalid option!");
      }
    }
  }

  private void listCourses() {
    List<Course> courses = courseService.getAllCourses();
    if (courses.isEmpty()) {
      System.out.println("No courses found.");
      return;
    }
    System.out.printf("%-5s %-10s %-40s %-7s%n", "ID", "Code", "Name", "Credits");
    for (Course c : courses) {
      System.out.printf("%-5d %-10s %-40s %-7d%n", c.getId(), c.getCourseCode(), c.getCourseName(), c.getCredits());
    }
  }

  private void addCourse() {
    System.out.print("Enter course code: ");
    String code = scanner.nextLine();
    System.out.print("Enter course name: ");
    String name = scanner.nextLine();
    System.out.print("Enter credits: ");
    int credits = getIntInput();
    if (courseService.createCourse(code, name, credits)) {
      System.out.println("Course added successfully.");
    }
  }

  private void updateCourse() {
    System.out.print("Enter course ID: ");
    int id = getIntInput();
    Course course = courseService.getCourseById(id);
    if (course == null) {
      System.out.println("Course not found.");
      return;
    }
    System.out.println("Current: " + course.getCourseCode() + ", " + course.getCourseName() + ", " + course.getCredits());
    System.out.print("New code (enter to keep): ");
    String code = scanner.nextLine();
    if (code.isEmpty()) code = course.getCourseCode();
    System.out.print("New name (enter to keep): ");
    String name = scanner.nextLine();
    if (name.isEmpty()) name = course.getCourseName();
    System.out.print("New credits (enter 0 to keep): ");
    int credits = getIntInput();
    if (credits == 0) credits = course.getCredits();
    if (courseService.updateCourse(id, code, name, credits)) {
      System.out.println("Course updated successfully.");
    }
  }

  private void deleteCourse() {
    System.out.print("Enter course ID: ");
    int id = getIntInput();
    if (courseService.deleteCourse(id)) {
      System.out.println("Course deleted successfully.");
    }
  }

  private void manageEnrollments() {
    while (true) {
      System.out.println("\nManage Enrollments");
      System.out.println("1. List Enrollments");
      System.out.println("2. Update Grade");
      System.out.println("3. Delete Enrollment");
      System.out.println("4. Back");
      System.out.print("Select option: ");

      int choice = getIntInput();
      switch (choice) {
        case 1:
          listEnrollments();
          break;
        case 2:
          updateEnrollmentGrade();
          break;
        case 3:
          deleteEnrollment();
          break;
        case 4:
          return;
        default:
          System.out.println("Invalid option!");
      }
    }
  }

  private void listEnrollments() {
    List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
    if (enrollments.isEmpty()) {
      System.out.println("No enrollments found.");
      return;
    }
    System.out.printf("%-5s %-10s %-40s %-15s %-5s %-6s%n", "ID", "Code", "Name", "Semester", "Grade", "Status");
    for (Enrollment e : enrollments) {
      System.out.printf("%-5d %-10s %-40s %-15s %-5.2f %-6b%n", e.getId(), e.getCourseCode(), e.getCourseName(), e.getSemester(), e.getGrade(), e.isEnrollmentStatus());
    }
  }

  private void updateEnrollmentGrade() {
    System.out.print("Enter enrollment ID: ");
    int id = getIntInput();
    System.out.print("Enter new grade (e.g., 3.5): ");
    double grade = getDoubleInput();
    if (enrollmentService.updateGrade(id, grade)) {
      System.out.println("Grade updated successfully.");
    }
  }

  private void deleteEnrollment() {
    System.out.print("Enter enrollment ID: ");
    int id = getIntInput();
    if (enrollmentService.deleteEnrollment(id)) {
      System.out.println("Enrollment deleted successfully.");
    }
  }

  private void showStudentMenu(User user) {
    Student student = studentService.getStudentByUserId(user.getId());
    if (student == null) {
      System.out.println("Student record not found. Contact admin.");
      return;
    }

    while (true) {
      System.out.println("\nStudent Menu");
      System.out.println("1. Enroll in a course");
      System.out.println("2. View my enrollments");
      System.out.println("3. Logout");
      System.out.print("Select option: ");

      int choice = getIntInput();
      switch (choice) {
        case 1:
          enrollCourse(student.getId());
          break;
        case 2:
          viewEnrollments(student.getId());
          break;
        case 3:
          System.out.println("Logging out...");
          return;
        default:
          System.out.println("Invalid option!");
      }
    }
  }

  private void enrollCourse(int studentId) {
    listCourses();
    System.out.print("Enter course ID to enroll: ");
    int courseId = getIntInput();
    System.out.print("Enter semester (e.g., Fall 2024): ");
    String semester = scanner.nextLine();
    if (enrollmentService.enrollStudent(studentId, courseId, semester)) {
      System.out.println("Enrolled successfully.");
    }
  }

  private void viewEnrollments(int studentId) {
    List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudentId(studentId);
    if (enrollments.isEmpty()) {
      System.out.println("No enrollments found.");
      return;
    }
    System.out.printf("%-5s %-10s %-40s %-15s %-5s %-6s%n", "ID", "Code", "Name", "Semester", "Grade", "Status");
    for (Enrollment e : enrollments) {
      System.out.printf("%-5d %-10s %-40s %-15s %-5.2f %-6b%n", e.getId(), e.getCourseCode(), e.getCourseName(), e.getSemester(), e.getGrade(), e.isEnrollmentStatus());
    }
  }

  private int getIntInput() {
    while (true) {
      try {
        return Integer.parseInt(scanner.nextLine());
      } catch (NumberFormatException e) {
        System.out.print("Invalid input. Enter a number: ");
      }
    }
  }

  private double getDoubleInput() {
    while (true) {
      try {
        return Double.parseDouble(scanner.nextLine());
      } catch (NumberFormatException e) {
        System.out.print("Invalid input. Enter a decimal number: ");
      }
    }
  }
}