class Bank {
    String bankName = "ABC Bank";
    String branch = "Chennai";
    
    void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Branch: " + branch);
    }
}

class SavingAccount extends Bank {
    int accountNumber = 123456;
    double balance = 50000.00;

    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

public class singleBank {
    public static void main(String[] args) {

        SavingAccount account = new SavingAccount();

        account.displayBankDetails();
        account.displayAccountDetails();
    }
}