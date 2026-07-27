import java.util.Scanner;
public class switchcal{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num 1:");
        int a = sc.nextInt();
        System.out.print("Enter num 2:");
        int b = sc.nextInt();
        System.out.print("Enter operator (+, -, *, /, %):");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+':
            System.out.println("Addition:" + (a+b));
            break;

            case '-':
            System.out.println("Subtraction:" + (a-b));
            break;

            case '*':
            System.out.println("Multiplication:" + (a*b));
            break;

            case '/':
            System.out.println("Quotient:" + (a/b));
            break;

            case '%':
            System.out.println("Reminder:" + (a%b));
            break;

            default:
                System.out.println("INVALID");
                break;
        }
        sc.close();

    }
}