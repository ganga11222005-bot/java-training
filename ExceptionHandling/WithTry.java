public class WithTry {
    public static void main (String[] args){
        try{
            int a = 10;
            int b = 30;
            int result = a/b;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Can't divided by zero");
        }
        System.out.println("Program continues...");


    }
}
