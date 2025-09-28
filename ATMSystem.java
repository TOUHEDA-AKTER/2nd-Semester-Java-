//question 5.
import java.util.Scanner;
public class ATMSystem {
    private double balance;

    public ATMSystem(double Balance) {
        this.balance = Balance;
    }

    public void checkBalance() {
        System.out.println("Current balance is: " + balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be greater than zero.");
            return;
        }
        balance += amount;
        System.out.println("deposited " + amount);
        checkBalance();
    }
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be greater than zero.");
            return;
        }
        if (amount > balance) {
            System.out.println("process the withdrawal.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrew " + amount);
        checkBalance();
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the balance for the ATM: ");
        double Balance = scanner.nextDouble();
        ATMSystem atm = new ATMSystem(Balance);

        while (true) {
            
            System.out.println("Choose an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter the amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    atm.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter the amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    atm.withdraw(withdrawAmount);
                    break;
                case 4:
                      System.out.println("Thank you for using for ATM");
                      scanner.close();
                      return;
                default:
                    System.out.println("Please try again.");
            }
        }
    }
}
