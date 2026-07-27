class Employee {
    String name = "Ganga";
    int employeeId = 101;

    void displayEmployeeDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
    }
}

class Manager extends Employee {
    String department = "IT";
    double salary = 50000;

    void displayManagerDetails() {
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
    }
}

public class singleEmp {
    public static void main(String[] args) {

        Manager m = new Manager();

        m.displayEmployeeDetails();
        m.displayManagerDetails();
    }
}