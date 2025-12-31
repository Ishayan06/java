import java.util.Scanner;


class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class  four {
    private double balance;
    private final double minbalance = 1000.0;
    
    public  four(double initial) {
        this.balance = initial;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. New balance:  " + balance);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }
    
    public void withdraw(double amount) throws InsufficientBalanceException {
        
        if (balance - amount < minbalance) {
            throw new InsufficientBalanceException(
                "Transaction failed! Minimum balance of  " + minbalance + 
                " must be maintained. Current balance:  " + balance
            );
        }
        
        balance -= amount;
        System.out.println("Withdrawal successful. New balance:  " + balance);
    }
    
    public double getBalance() {
        return balance;
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter initial balance:  ");
        double initial = scanner.nextDouble();
         four account = new  four(initial);
        
        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose(1-4): ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount:  ");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;
                    
                case 2:
                    System.out.print("Enter withdrawal amount:  ");
                    double withdrawAmount = scanner.nextDouble();
                    try {
                        account.withdraw(withdrawAmount);
                    } catch (InsufficientBalanceException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                    
                case 3:
                    System.out.println("Current balance:  " + account.getBalance());
                    break;
                    
                case 4:
                    System.out.println("Thank you for using our banking system!");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Invalid option! Please choose 1-4");
            }
        }
    }
}