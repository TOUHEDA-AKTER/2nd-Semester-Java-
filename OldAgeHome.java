//question.6
package oldagehome;
import java.util.Scanner;
public class OldAgeHome {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Old Age Home Admission System.");

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Enter Health Status (Good/Poor): ");
        String healthStatus = scanner.nextLine().toLowerCase();

        System.out.print("Can they afford the charges? (Yes/No): ");
        String afford = scanner.nextLine().toLowerCase();

        if (age >= 60) {
            if (healthStatus.equals("good")) {
                if (afford.equals("yes")) {
                    System.out.println("Admission Allowed: The parent is eligible.");
                } else {
                    System.out.println("Admission Denied:  required.");
                }
            } else {
                System.out.println("Admission Denied: Health status needs to be good.");
            }
        } else {
            System.out.println("Admission Denied: Age must be 60 or above.");
        }
        scanner.close();
    }
}
