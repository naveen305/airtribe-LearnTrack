package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Entry point and console UI for LearnTrack.
 * Delegates all business logic to service classes.
 */
public class Main {

    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to LearnTrack - Student & Course Management System");

        while (running) {
            displayMainMenu();
            int choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    studentManagementMenu(scanner);
                    break;
                case 2:
                    courseManagementMenu(scanner);
                    break;
                case 3:
                    enrollmentManagementMenu(scanner);
                    break;
                case 4:
                    System.out.println("Exiting LearnTrack. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number between 1 and 4.");
            }
        }

        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n======= LEARNTRACK MAIN MENU =======");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
    }

    // ==================== STUDENT MANAGEMENT ====================

    private static void studentManagementMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n======= STUDENT MANAGEMENT =======");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("6. Back to Main Menu");

            int choice = readInt(scanner, "Enter your choice: ");
            switch (choice) {
                case 1:
                    handleAddStudent(scanner);
                    break;
                case 2:
                    handleViewAllStudents();
                    break;
                case 3:
                    handleSearchStudent(scanner);
                    break;
                case 4:
                    handleUpdateStudent(scanner);
                    break;
                case 5:
                    handleDeactivateStudent(scanner);
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number between 1 and 6.");
            }
        }
    }

    private static void handleAddStudent(Scanner scanner) {
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Enter email (leave blank to skip): ");
        String email = scanner.nextLine();
        System.out.print("Enter batch: ");
        String batch = scanner.nextLine();

        try {
            Student student;
            if (email.trim().isEmpty()) {
                student = studentService.addStudent(firstName, lastName, batch);
            } else {
                student = studentService.addStudent(firstName, lastName, email, batch);
            }
            System.out.println("Student added successfully!");
            printStudent(student);
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleViewAllStudents() {
        ArrayList<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- All Students (" + students.size() + ") ---");
        for (Student student : students) {
            printStudent(student);
        }
    }

    private static void handleSearchStudent(Scanner scanner) {
        int id = readInt(scanner, "Enter student ID: ");
        try {
            Student student = studentService.findStudentById(id);
            printStudent(student);
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleUpdateStudent(Scanner scanner) {
        int id = readInt(scanner, "Enter student ID to update: ");
        System.out.println("Leave any field blank to keep its current value.");
        System.out.print("New first name: ");
        String firstName = scanner.nextLine();
        System.out.print("New last name: ");
        String lastName = scanner.nextLine();
        System.out.print("New email: ");
        String email = scanner.nextLine();
        System.out.print("New batch: ");
        String batch = scanner.nextLine();

        try {
            Student updated = studentService.updateStudent(id, firstName, lastName, email, batch);
            System.out.println("Student updated successfully!");
            printStudent(updated);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleDeactivateStudent(Scanner scanner) {
        int id = readInt(scanner, "Enter student ID to deactivate: ");
        try {
            studentService.deactivateStudent(id);
            System.out.println("Student " + id + " has been deactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printStudent(Student student) {
        System.out.println("ID: " + student.getId()
                + " | Name: " + student.getDisplayName()
                + " | Email: " + student.getEmail()
                + " | Active: " + student.isActive());
    }

    // ==================== COURSE MANAGEMENT ====================

    private static void courseManagementMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n======= COURSE MANAGEMENT =======");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Activate Course");
            System.out.println("4. Deactivate Course");
            System.out.println("5. Back to Main Menu");

            int choice = readInt(scanner, "Enter your choice: ");
            switch (choice) {
                case 1:
                    handleAddCourse(scanner);
                    break;
                case 2:
                    handleViewAllCourses();
                    break;
                case 3:
                    handleToggleCourseStatus(scanner, true);
                    break;
                case 4:
                    handleToggleCourseStatus(scanner, false);
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number between 1 and 5.");
            }
        }
    }

    private static void handleAddCourse(Scanner scanner) {
        System.out.print("Enter course name: ");
        String name = scanner.nextLine();
        System.out.print("Enter course description: ");
        String description = scanner.nextLine();
        int duration = readInt(scanner, "Enter duration in weeks: ");

        try {
            Course course = courseService.addCourse(name, description, duration);
            System.out.println("Course added successfully!");
            printCourse(course);
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleViewAllCourses() {
        ArrayList<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        System.out.println("\n--- All Courses (" + courses.size() + ") ---");
        for (Course course : courses) {
            printCourse(course);
        }
    }

    private static void handleToggleCourseStatus(Scanner scanner, boolean active) {
        String action = active ? "activate" : "deactivate";
        int id = readInt(scanner, "Enter course ID to " + action + ": ");
        try {
            courseService.setCourseActiveStatus(id, active);
            System.out.println("Course " + id + " is now " + (active ? "ACTIVE." : "INACTIVE."));
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printCourse(Course course) {
        System.out.println("ID: " + course.getId()
                + " | Course: " + course.getCourseName()
                + " | Duration: " + course.getDurationInWeeks() + " weeks"
                + " | Active: " + course.isActive()
                + " | Description: " + course.getDescription());
    }

    // ==================== ENROLLMENT MANAGEMENT ====================

    private static void enrollmentManagementMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n======= ENROLLMENT MANAGEMENT =======");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View Enrollments for a Student");
            System.out.println("3. Mark Enrollment as Completed");
            System.out.println("4. Mark Enrollment as Cancelled");
            System.out.println("5. Back to Main Menu");

            int choice = readInt(scanner, "Enter your choice: ");
            switch (choice) {
                case 1:
                    handleEnrollStudent(scanner);
                    break;
                case 2:
                    handleViewStudentEnrollments(scanner);
                    break;
                case 3:
                    handleUpdateEnrollmentStatus(scanner, EnrollmentStatus.COMPLETED);
                    break;
                case 4:
                    handleUpdateEnrollmentStatus(scanner, EnrollmentStatus.CANCELLED);
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number between 1 and 5.");
            }
        }
    }

    private static void handleEnrollStudent(Scanner scanner) {
        int studentId = readInt(scanner, "Enter student ID: ");
        int courseId = readInt(scanner, "Enter course ID: ");
        try {
            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("Enrollment created successfully!");
            printEnrollment(enrollment);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleViewStudentEnrollments(Scanner scanner) {
        int studentId = readInt(scanner, "Enter student ID: ");
        try {
            ArrayList<Enrollment> list = enrollmentService.listEnrollmentsForStudent(studentId);
            if (list.isEmpty()) {
                System.out.println("No enrollments found for student ID " + studentId + ".");
                return;
            }
            System.out.println("\n--- Enrollments for Student " + studentId + " ---");
            for (Enrollment enrollment : list) {
                printEnrollment(enrollment);
            }
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleUpdateEnrollmentStatus(Scanner scanner, EnrollmentStatus status) {
        int enrollmentId = readInt(scanner, "Enter enrollment ID: ");
        try {
            Enrollment updated = enrollmentService.updateEnrollmentStatus(enrollmentId, status);
            System.out.println("Enrollment updated to " + status + ":");
            printEnrollment(updated);
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printEnrollment(Enrollment enrollment) {
        System.out.println("Enrollment ID: " + enrollment.getId()
                + " | Student ID: " + enrollment.getStudentId()
                + " | Course ID: " + enrollment.getCourseId()
                + " | Date: " + enrollment.getEnrollmentDate()
                + " | Status: " + enrollment.getStatus());
    }

    // ==================== INPUT HELPER ====================

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid integer.");
            }
        }
    }
}
