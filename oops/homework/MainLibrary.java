class Library {
    private int bookId;
    private String bookName;
    private String author;
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }
    public int getBookId() {
        return bookId;
    }
    public void setBookName(String bookName) {
        this.bookName = bookName;
    }
    public String getBookName() {
        return bookName;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getAuthor() {
        return author;
    }

}
public class MainLibrary {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.setBookId(1234);
        lib.setBookName("Java Programming");
        lib.setAuthor("James Gosling");

        System.out.println("Book ID: " + lib.getBookId());
        System.out.println("Book Name: " + lib.getBookName());
        System.out.println("Author: " + lib.getAuthor());
    }
    
}
