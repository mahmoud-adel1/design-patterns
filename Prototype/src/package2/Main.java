package package2;

import java.util.Collection;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {
        Author author = new Author("Bruce", "Eckel");
        Book book = new Book("Thinking in Java", author);
        book.show();
        Book copiedBook;
        try {
            copiedBook = (Book) book.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }

        book.getAuthor().setLastName("Lee");
        copiedBook.show();
        

    }
}
