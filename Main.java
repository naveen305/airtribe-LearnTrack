import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static StudentService studentService = new StudentService();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice = 0;

        while (choice != 4) {

            displayMenu();

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {

                addStudent(scanner);
                viewAllStudents();

            } else if (choice == 2) {

                System.out.println("Course Management - Coming soon");

            } else if (choice == 3) {

                System.out.println("Enrollment Management - Coming soon");

            } else if (choice == 4) {

                System.out.println("Exiting the program. Goodbye!");

            } else {

                System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    public static void displayMenu() {

        System.out.println("\n======= LEARNTRACK =======");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
    }

    public static void addStudent(Scanner scanner) {

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter batch: ");
        String batch = scanner.nextLine();

        Student student = studentService.addStudent(
                firstName,
                lastName,
                email,
                batch
        );

        System.out.println("Student added successfully!");
        System.out.println("Total students: " 
                + studentService.getStudentCount());

        displayStudentDetails(student);
    }

    public static void displayStudentDetails(Student student) {

        System.out.println("======= STUDENT DETAILS =======");
        System.out.println("ID: " + student.getId());
        System.out.println("First Name: " + student.getFirstName());
        System.out.println("Last Name: " + student.getLastName());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Batch: " + student.getBatch());
        System.out.println("Active: " + student.isActive());
        System.out.println("Display Name: " + student.getDisplayName());
    }

    public static void viewAllStudents() {

        ArrayList<Student> students = studentService.listStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("======= ALL STUDENTS =======");

        for (Student student : students) {
            displayStudentDetails(student);
        }

        System.out.println("Total students: " + students.size());
    }
}