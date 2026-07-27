public class stringBuffer {
    public static void main (String[] args) {
        StringBuffer sb = new StringBuffer("Ganga");
        sb.append(" R");
        System.out.println("Append :" + sb);
        sb.insert(5, " River");
        System.out.println("Insert :" + sb);

    }    
}
