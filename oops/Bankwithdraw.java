class Bank {
    private int balance;
    public void setBalance (int balance) {
        this.balance = balance;
    }
    public void withdraw (int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        } else {
            System.out.println("Insufficient amount");
        }
    }   
}
public class Bankwithdraw {
    public static void main(String[] args) {
        Bank b = new Bank();
        b.setBalance(5000);
        b.withdraw(6000); 
    }
}