
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Student student = new Student(
            101,
            "John",
            "Doe",
            "john@example.com",
            "Java-01"
        );


        System.out.println(student.getId());
        System.out.println(student.getFirstName());
        System.out.println(student.getLastName());
        System.out.println(student.getEmail());
        System.out.println(student.getBatch());
        System.out.println(student.isActive());

        Scanner scanner = new Scanner(System.in);

        int choice = 0;

        while (choice != 4) {

            displayMenu();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                addStudent(scanner);
            } else if (choice == 2) {

            } else if (choice == 3) {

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
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();

        System.out.print("Enter student ID: ");
        int studentId = scanner.nextInt();

        while (!isValidStudentId(studentId)) {
            System.out.println("Invalid student ID.");
            System.out.print("Enter student ID again: ");
            studentId = scanner.nextInt();
        }

        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        while (!isValidAge(age)) {
            System.out.println("Invalid age. Please enter a positive age between 18 and 70.");
            System.out.print("Enter Age again: ");
            age = scanner.nextInt();
        }

        boolean isActive = true;

        displayStudentDetails(studentName, studentId, age, isActive);
    }


    public static boolean isValidStudentId(int studentId) {
        return studentId > 0;
    }

    public static boolean isValidAge(int age) {
        return age >= 18 && age <= 70;
    }

    public static void displayStudentDetails(String studentName, int studentId, int age, boolean isActive) {
        displayStudentDetails(studentName, studentId);
        System.out.println("Age: " + age);
        System.out.println("Active: " + isActive);
    }

    public static void displayStudentDetails(String studentName, int studentId) {
        System.out.println("======= STUDENT DETAILS =======");
        System.out.println("Name: " + studentName);
        System.out.println("ID: " + studentId);
    }
}
