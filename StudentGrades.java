//(question:2)
package studentgrades;
import java.util.Scanner;
public class StudentGrades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
            System.out.println("Welcome to the Student Grades Calculator:");

        while (true) {
            try {
                System.out.print("Enter the student's name: ");
                String name = scanner.nextLine();

                if (name.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting the program. Goodbye!");
                        break;
                }
                System.out.print("Enter the student's marks (0-100): ");
                int marks = Integer.parseInt(scanner.nextLine());

                if (marks < 0 || marks > 100) {
                    System.out.println("Error: Marks should be between 0 and 100. Please try again.");
                    continue;
                }
                 char grade = calculateGrade(marks);
                System.out.println("Student Name: " + name);
                System.out.println("Marks: " + marks);
                System.out.println("Grade: " + grade);

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numeric values for marks.");
            }
            System.out.println();
        }
        scanner.close();
    }
    private static char calculateGrade(int marks) {
        if (marks >= 90) {
            return 'A';
        } else if (marks >= 80) {
            return 'B';
        } else if (marks >= 70) {
            return 'C';
        } else if (marks >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
