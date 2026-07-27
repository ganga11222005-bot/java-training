import java.util.Scanner;

class ATM {
    private String name;
    private long accountNo;
    private int pin;
    private double balance;

    ATM(String name, long accountNo, int pin, double balance) {
        this.name = name;
        this.accountNo = accountNo;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean checkPin(int enteredPin) {
        return enteredPin == pin;
    }

    public void accountDetails() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Account Holder : " + name);
        System.out.println("Account Number : " + accountNo);
        System.out.println("Balance        : " + balance);
    }
    public void checkBalance() {
        System.out.println("Available Balance : " + balance);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("₹" + amount + " Deposited Successfully.");
        System.out.println("Current Balance : ₹" + balance);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Please Collect Your Cash.");
            System.out.println("Remaining Balance : ₹" + balance);
        } else {
            System.out.println("Insufficient Balance.");
        }
    }
}

public class ATM_management {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CREATE ATM ACCOUNT =====");

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        long accountNo = sc.nextLong();

        System.out.print("Set ATM PIN: ");
        int pin = sc.nextInt();

        System.out.print("Enter Initial Balance: ₹");
        double balance = sc.nextDouble();
        ATM atm = new ATM(name, accountNo, pin, balance);

        System.out.println("\n===== ATM LOGIN =====");
        System.out.print("Enter ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (atm.checkPin(enteredPin)) {

            int choice;

            do {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Account Details");
                System.out.println("2. Check Balance");
                System.out.println("3. Deposit");
                System.out.println("4. Withdraw");
                System.out.println("5. Exit");
                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        atm.accountDetails();
                        break;

                    case 2:
                        atm.checkBalance();
                        break;

                    case 3:
                        System.out.print("Enter Deposit Amount: ₹");
                        double deposit = sc.nextDouble();
                        atm.deposit(deposit);
                        break;

                    case 4:
                        System.out.print("Enter Withdraw Amount: ₹");
                        double withdraw = sc.nextDouble();
                        atm.withdraw(withdraw);
                        break;

                    case 5:
                        System.out.println("Thank You for Using Our ATM.");
                        break;

                    default:
                        System.out.println("Invalid Choice.");
                }

            } while (choice != 5);

        } else {
            System.out.println("Incorrect PIN! Access Denied.");
        }

        sc.close();
    }
}