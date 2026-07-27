class Bank {
    String bankName = "ABC Bank";

    void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
    }
}

class SavingAccount extends Bank {
    int accountNumber = 101;
    double balance = 50000;

    void displaySavingAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SalaryAccount extends SavingAccount {

    double salary = 60000;

    void displaySalaryAccount() {
        
        super.displayBankDetails();
        super.displaySavingAccount();

        System.out.println("Salary: " + salary);
    }
}

public class MultiLevelBank {
    public static void main(String[] args) {

        SalaryAccount account = new SalaryAccount();

        account.displaySalaryAccount();
    }
}