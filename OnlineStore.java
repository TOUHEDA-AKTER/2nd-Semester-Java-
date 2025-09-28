//Question.9:
package onlinestore;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class OnlineStore {

     public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
        List<String> cart = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add Product");
            System.out.println("2. View Cart");
            System.out.println("3. Checkout");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter product name: ");
                    String product = scanner.next();
                    cart.add(product);
                    System.out.println(product + " added to cart.");
                    break;
                case 2:
                    System.out.println("Your Cart:");
                    for (String item : cart) {
                        System.out.println("- " + item);
                    }
                    break;
                case 3:
                    System.out.println("Thank you for your purchase!");
                    cart.clear();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}    
