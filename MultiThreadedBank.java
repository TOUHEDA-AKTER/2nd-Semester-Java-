//Question :8
class BankAccount {
    private double balance;
       public BankAccount(double Balance) {
        this.balance = Balance;
    }

    
    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() + " deposited: " + amount + ", New Balance: " + balance);
    }

   
    public synchronized void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " withdrew: " + amount + ", New Balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + " attempted to withdraw: " + amount + " - Insufficient funds!");
        }
    }
}

class BankTask implements Runnable {
    private BankAccount account;

    public BankTask(BankAccount account) {
        this.account = account;
    }

   
    public void run() {
       
        for (int i = 0; i < 3; i++) {
            account.deposit(100);
            account.withdraw(50);
        }
    }
}

public class MultiThreadedBank {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(500); 

        
        Thread t1 = new Thread(new BankTask(account), "Customer 1");
        Thread t2 = new Thread(new BankTask(account), "Customer 2");

      
        t1.start();
        t2.start();
    }
}