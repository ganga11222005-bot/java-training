import java.util.Scanner;

public class average_of_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("===CALCULATE AVERAGE OF 3 NUMBERS===\n");
        System.out.print("Enter the first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter the second number: ");
        double num2 = sc.nextDouble();
        System.out.print("Enter the third number: ");
        double num3 = sc.nextDouble();

        double sum = num1 + num2 + num3;
        double average = sum / 3.0;
        
        System.out.println("\n===RESULT===\n");
        System.out.println("Number 1: " + num1);
        System.out.println("Number 2: " + num2);
        System.out.println("Number 3: " + num3);
        System.out.println("The average of the three numbers is: " + average);

        sc.close();
    }
}