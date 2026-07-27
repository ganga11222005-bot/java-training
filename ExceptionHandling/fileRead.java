import java.io.FileReader;

public class fileRead {
    public static void main (String[] args){
        try{
            FileReader fr = new FileReader("data.txt");
            System.out.println("File Opened");

            int ch;
            while ((ch = fr.read()) != -1){
                System.out.print((char) ch);
            }
            fr.close();
        } catch (Exception e) {
            System.out.println("File not found");
        }
    }    
}
