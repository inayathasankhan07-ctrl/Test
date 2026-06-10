import java.util.Scanner;

class BankAccount {
    private double balance;

    // Constructor
    BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    // Deposit Method
    void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit failed: Amount must be positive");
        }
    }

    // Withdraw Method
    void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal failed: Invalid amount");
        }
        else if (amount > balance) {
            System.out.println("Withdrawal failed: Insufficient balance");
        }
        else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    // Getter Method
    double getBalance() {
        return balance;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Initial Balance: ");
        double initialBalance = sc.nextDouble();

        BankAccount acc = new BankAccount(initialBalance);
        int choice;
        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch(choice) {
				
                case 1:
                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    acc.deposit(depositAmount);
                    break;

                case 2:
                    System.out.print("Enter Withdrawal Amount: ");
                    double withdrawAmount = sc.nextDouble();
                    acc.withdraw(withdrawAmount);
                    break;

                case 3:
                    System.out.println("Current Balance: " + acc.getBalance());
                    break;

                case 4:
                    System.out.println("Thank You for Using Bank System.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
		while(choice != 4);
    }
}