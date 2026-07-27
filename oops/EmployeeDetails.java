class Employee {
    int empid;
    String empname;
    double salary;
    long mobile;
    String address;

    void displayDetails() {
        System.out.println("Employee ID: " + empid);
        System.out.println("Employee Name: " + empname);
        System.out.println("Salary: " + salary);
        System.out.println("Mobile: " + mobile);
        System.out.println("Address: " + address);
    }
}
public class EmployeeDetails {
    public static void main(String[] args) {
        Employee emp1 = new Employee();
        emp1.empid = 101;
        emp1.empname = "GANGA";
        emp1.salary = 100000;
        emp1.mobile = 9876543210L;
        emp1.address = "CHENNAI";

        emp1.displayDetails();
    }
}
