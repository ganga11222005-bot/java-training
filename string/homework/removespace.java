public class removespace {
    public static void main(String[] args) {
        String str = "Hello World! This is ganga.";
        System.out.println("Original String: " + str);
        String result = str.replace(" ", "");
        System.out.println("String after removing spaces: " + result);
    }
}