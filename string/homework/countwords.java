public class countwords {
    public static void main(String[] args) {
        String str = "Hello, this is ganga. doing java programming";
        System.out.println("Original String: " + str);
        String[] words = str.split(" ");
        int wordCount = words.length;
        System.out.println("Number of words: " + wordCount);
    }
}
