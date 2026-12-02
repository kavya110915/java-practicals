import java.util.Scanner;

class Account {

    private int accountNumber;
    private double balance;

    static int userCount;

    // Static block
    static {
        userCount = 0;
    }

    // Constructor
    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        userCount++;
    }

    // Deposit method
    public void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient balance!"
            );
        }

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        balance = balance - amount;

        System.out.println("Please collect your cash.");
    }

    // Balance inquiry
    public void checkBalance() {
        System.out.println("Current Balance = ₹" + balance);
    }

    // Static method
    public static void displayUserCount() {
        System.out.println("Total users: " + userCount);
    }
}


public class ATM {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account = new Account(101, 5000);

        int choice;

        do {

            System.out.println("\n===== ATM MACHINE =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance Inquiry");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        double depositAmount = sc.nextDouble();

                        account.deposit(depositAmount);
                        break;

                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        double withdrawAmount = sc.nextDouble();

                        account.withdraw(withdrawAmount);
                        break;

                    case 3:
                        account.checkBalance();
                        break;

                    case 4:
                        System.out.println("Thank you for using ATM.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (InsufficientBalanceException e) {

                System.out.println("Exception: " + e.getMessage());

            } catch (ArithmeticException e) {

                System.out.println("Arithmetic Exception occurred.");

            }

        } while (choice != 4);

        Account.displayUserCount();

        sc.close();
    }
}