class  Student {
    private int studentid;
    private String studentname;
    private double marks;
    public void setstudentid(int studentid) {
        this.studentid = studentid;
    }
    public void setstudentname(String studentname) {
        this.studentname = studentname;
    }
    public void setmarks(double marks) {
        this.marks = marks;
    }
    public int getstudentid() {
        return studentid;
    }
    public String getstudentname() {
        return studentname;
    }
    public double getmarks() {
        return marks;
    }
}
public class studentencap {
    public static void main(String[] args){
        Student s =new Student();
        s.setstudentid(101);
        s.setstudentname("GANGA");
        s.setmarks(95);

        System.out.println("Student ID:"+s.getstudentid());
        System.out.println("Student Name:"+s.getstudentname());
        System.out.println("Student Marks:"+s.getmarks());

    }
}

