class Employee {
    private int empid;
    private String empname;
    private double salary;
    public void setempid(int empid) {
        this.empid = empid;
    }
    public void setempname(String empname) {
        this.empname = empname;
    }
    public void setsalary(double salary) {
        this.salary = salary;   
    }
    public int getempid() {
        return empid;
    }
    public String getempname() {
        return empname;
    }
    public double getsalary() {
        return salary;
    }
}
public class EmpEncap {
    public static void main(String[] args){
        Employee emp =new Employee();
        emp.setempid(101);
        emp.setempname("ganga");
        emp.setsalary(50000);

        System.out.println("Employee ID:"+emp.getempid());
        System.out.println("Employee name:"+emp.getempname());
        System.out.println("Employee Salary:"+emp.getsalary());

    }
}
