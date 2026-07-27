class mobile {
    private String brand;
    private double price;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}

public class Mainmobile {
    public static void main(String[] args) {

        mobile M = new mobile();
        mobile M1 = new mobile();

        M.setBrand("Samsung");
        M.setPrice(999.99);

        M1.setBrand("Apple");
        M1.setPrice(1299.99);

        System.out.println("Mobile Brand: " + M.getBrand());
        System.out.println("Mobile Price: " + M.getPrice());

        System.out.println("Mobile Brand: " + M1.getBrand());
        System.out.println("Mobile Price: " + M1.getPrice());
    }
}