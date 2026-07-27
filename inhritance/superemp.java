class Employee {
    int empid;
    String name;
    Employee(int empid, String name) {
        this.empid = empid;
        this.name = name;
    }
    void display() {
        System.out.println("Employee ID: " + empid);
        System.out.println("Employee Name: " + name);
    }
}
class Developer extends Employee {
    String programmingLanguage;
    Developer(int empid, String name, String programmingLanguage) {
        super(empid, name);
        this.programmingLanguage = programmingLanguage;
    }
    void writecpode() {
        System.out.println("Writing code in " + programmingLanguage);
    }
}
class teamleader extends Developer {
    int teamsize;
    teamleader(int empid, String name, String programmingLanguage, int teamsize) {
        super(empid, name, programmingLanguage);
        this.teamsize = teamsize;
    }
    void leadteam() {
        System.out.println("Leading a team of " + teamsize + " developers.");
    }
}
public class superemp {
    public static void main(String[] args) {
        teamleader tl = new teamleader(101, "GANGA", "Java", 5);
        tl.display();
        tl.writecpode();
        tl.leadteam();
    }
}
