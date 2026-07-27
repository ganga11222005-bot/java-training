class Person {
    String name = "Ganga";
    int age = 20;
    String dept = "CSBS";
    void displayPerson(){
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Department:" + dept);
    }
}
class student extends Person {
    int marks = 95;
    void result() {
        super.displayPerson();
        System.out.println("Mark:" + marks);
        if (marks >= 50){
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }    
    }
}
public class StudentDemo {
    public static void main(String[] args) {
        student s = new student();
        s.result();
    }
}

