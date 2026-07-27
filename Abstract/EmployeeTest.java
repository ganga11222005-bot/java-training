abstract class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
    abstract double salary(); //Abstract
    void show() {
        System.out.println(name + "| ID :" + id + "| salary :" + salary());
    }
}
class Manager extends Employee {
    Manager(String name, int id){
        super(name , id);
    }
    double salary() {
        return 60000;
    }
}
class Developer extends Employee {
    Developer(String name, int id){
        super(name , id);
    }
    double salary() {
        return 40000;
    }
}
class Intern extends Employee {
    Intern(String name, int id){
        super(name , id);
    }
    double salary() {
        return 20000;
    }
}
public class EmployeeTest {
    public static void main(String[] args) {
        Employee e1 = new Manager("Ganga", 101);
        Employee e2 = new Developer("Ravi", 102);
        Employee e3 = new Intern("Sita", 103);

        e1.show();
        e2.show();
        e3.show();
    }
}