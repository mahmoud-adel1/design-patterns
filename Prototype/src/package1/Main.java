package package1;

public class Main {

    public static void main(String[] args) {
        Book book = new Book("Thinking in Java", "Bruce Eckel");
        book.show();
        Book copiedBook = (Book) book.clone();
        book.setTitle("Think in java");
        copiedBook.show();

    }
}
