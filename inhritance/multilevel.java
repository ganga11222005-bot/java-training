class Account {
    double balance = 100000;
    void display() {
        System.out.println("Balance: " + balance);
    }
}
class SavingAccount extends Account {
    void calculateInterest() {
        double interest = balance * 0.05;
        System.out.println("Interest: " + interest);
    }
}
class salaryAccount extends SavingAccount {
    void salarycredit() {
        System.out.println("Monthly Salary credited.");
    }
}
public class multilevel {
    public static void main(String[] args) {      
        salaryAccount sal = new salaryAccount();
        sal.display();
        sal.calculateInterest();
        sal.salarycredit();
    }
}
