public class stringBuffer {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Hello");
        
        sb.append(" World");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        sb.delete(0,5);
        System.out.println(sb.reverse());
    }
    
}
