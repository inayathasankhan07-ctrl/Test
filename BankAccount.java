import java.util.Scanner;

class BankAccount {

    private double balance;
    private int pin;

    // Constructor
    BankAccount(double initialBalance, int userPin) {
        balance = initialBalance;
        pin = userPin;
    }

    // PIN Verification Method
    boolean verifyPin(int enteredPin) {

        if(pin == enteredPin) {
            return true;
        }
        else {
            System.out.println("Incorrect PIN!");
            return false;
        }
    }

    // Deposit Method
    void deposit(double amount) {

        if(amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
        else {
            System.out.println("Deposit failed: Amount must be positive");
        }
    }

    // Withdraw Method
    void withdraw(double amount) {

        if(amount <= 0) {
            System.out.println("Withdrawal failed: Invalid amount");
        }

        else if(amount > balance) {
            System.out.println("Withdrawal failed: Insufficient balance");
        }

        else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    // Check Balance Method
    double getBalance() {
        return balance;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initial Setup
        System.out.print("Create Your PIN: ");
        int userPin = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = sc.nextDouble();

        // Create Account
        BankAccount acc = new BankAccount(initialBalance, userPin);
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

                    // PIN Authentication BEFORE transaction
                    System.out.print("Enter PIN: ");
                    int depositPin = sc.nextInt();

                    if(acc.verifyPin(depositPin)) {
                        acc.deposit(depositAmount);
                    }

                    break;

                case 2:

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    // PIN Authentication BEFORE transaction
                    System.out.print("Enter PIN: ");
                    int withdrawPin = sc.nextInt();

                    if(acc.verifyPin(withdrawPin)) {
                        acc.withdraw(withdrawAmount);
                    }

                    break;

                case 3:

                    // PIN Authentication BEFORE balance check
                    System.out.print("Enter PIN: ");
                    int balancePin = sc.nextInt();

                    if(acc.verifyPin(balancePin)) {
                        System.out.println("Current Balance: " + acc.getBalance());
                    }

                    break;

                case 4:

                    System.out.println("Thank You for Using Bank System.");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while(choice != 4);
    }
}
