import java.util.Scanner;

public class Username {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        if (username.equals("Ganga")) {
            System.out.println("Valid Username");
        } else {
            System.out.println("Invalid Username");
        }

        sc.close();
    }
}
