class ATM {
    private String accountholderName;
    private int pin;
    public ATM(String accountholderName, int pin) {
        this.accountholderName = accountholderName;
        this.pin = pin;
    }
    public String getAccountholderName() {
        return accountholderName;
    }
    public void setAccountholderName(String accountholderName) {
        this.accountholderName = accountholderName;
    }
    public int getPin() {
        return pin;
    }
}
public class MainATM {
    public static void main(String[] args) {
        ATM atm1 = new ATM("Raja", 1234);
        ATM atm2 = new ATM("Rani", 5678);

        System.out.println("Account Holder Name: " + atm1.getAccountholderName());
        System.out.println("PIN Number: " + atm1.getPin());

        System.out.println("Account Holder Name: " + atm2.getAccountholderName());
        System.out.println("PIN Number: " + atm2.getPin());
    }
}
