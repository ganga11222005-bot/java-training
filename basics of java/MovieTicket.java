public class MovieTicket {
    public static void main (String[] args){
        String theaterName = "Cinepark";
        String movieName = "Leo";
        String customerName = "Ganga";
        String showTime = "7:00 PM";

        int ticketPrice = 150;
        int no_of_Tickets = 4;
        int totalprice = ticketPrice * no_of_Tickets;

        System.out.println("==== MOVIE TICKET ====");
        System.out.println("Theater Name: " + theaterName);
        System.out.println("Movie Name: " + movieName);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Show Time: " + showTime);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Number of Tickets: " + no_of_Tickets);
        System.out.println("====================");
        System.out.println("Total Price: " + totalprice);
        System.out.println("====================");
    }
}
