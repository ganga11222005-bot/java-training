public class coffeeshopbilling{
    public static void main (String[] args){
        int coffee = 80;
        int sandwich = 200;
        int juice = 100;
        int pizza = 250;
        int momos = 120;

        int total = coffee + sandwich + juice + pizza + momos;
        double tax = total * 0.08;
        double finalBill = total + tax;

        System.out.println("====COFFEE SHOP BILLING====");
        System.out.println("Coffee:" +coffee);
        System.out.println("Sandwich:" + sandwich);
        System.out.println("Juice:" + juice);
        System.out.println("Pizza:" + pizza);
        System.out.println("Momos:" + momos);
        System.out.println("Total:" + total);
        System.out.println("Tax:" + tax);
        System.out.println("-----------------------------");
        System.out.println("Final Bill:" + finalBill);
        System.out.println("-----------------------------");
    
    }
}