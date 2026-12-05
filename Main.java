import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();

         System.out.print("Enter student ID: ");
         int studentId = scanner.nextInt();

         if(studentId <= 0) {
             System.out.println("Invalid student ID. Please enter a positive integer.");
             return;
         }

         System.out.print("Enter age: ");
         int age = scanner.nextInt();
         
         if(age < 18 || age > 70) {
             System.out.println("Invalid age. Please enter a positive age between 18 and 70.");
             return;
         }

         boolean isActive = true;

        System.out.println("======= STUDENT DETAILS =======");
        System.out.println("Name: " + studentName);
        System.out.println("ID: " + studentId);
        System.out.println("Age: " + age);
        System.out.println("Active: " + isActive);

        scanner.close();
    }
}