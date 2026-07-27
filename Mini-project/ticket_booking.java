import java.util.Scanner; 
class passenger {
    private String name;
    private int age;
    private String source;
    private String destination;
    private int distance;
    passenger(String name, int age, String source, String destination, int distance) {
        this.name = name;
        this.age = age;
        this.source = source;
        this.destination = destination;
        this.distance = distance;
    }
    public void passengerDetails() {
        System.out.println("\n----- Passenger Details -----");
        System.out.println("Passenger Name : " + name);
        System.out.println("Passenger Age  : " + age);
        System.out.println("Passenger Source : " + source);
        System.out.println("Passenger Destination : " + destination);
        System.out.println("Distance in km: " + distance);
        if (distance < 10) {
            System.out.println("Payment: Rs." + (distance * 2));
        } else if (distance >= 10 && distance < 50) {
            System.out.println("Payment: Rs." + (distance * 5));
        } else if (distance >= 50 && distance < 100) {
            System.out.println("Payment: Rs." + (distance * 10));
        } else {
            System.out.println("Payment: Rs." + (distance * 15));
        }
    }
}

public class ticket_booking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Ticket Booking System");
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Passenger Age: ");
        int age = sc.nextInt();
        sc.nextLine(); // Consume the newline character
        System.out.print("Enter Passenger Source: ");
        String source = sc.nextLine();
        System.out.print("Enter Passenger Destination: ");
        String destination = sc.nextLine();
        System.out.print("Enter Distance: ");
        int distance = sc.nextInt();
        passenger p = new passenger(name, age, source, destination, distance);
        p.passengerDetails();

    }
    
}
