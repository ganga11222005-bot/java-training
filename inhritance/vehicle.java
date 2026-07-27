class vehicleDemo {
    String VehicleName = "Maruthi";
    String vehiclenum = "TN 19 6872";
    
}
class car extends vehicleDemo {
    String fueltype = "Petrol";

    void displayvehicle() {
        System.out.println("Vehicle Name:" + VehicleName);
        System.out.println("Vehicle Number:" + vehiclenum);
        System.out.println("Fuel type:" + fueltype);
    }
}
public class vehicle {
    public static void main(String[] args) {
    car c = new car();
    c.displayvehicle();
    }
}
