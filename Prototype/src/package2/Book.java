package package2;

public class Book implements Cloneable {

    private String title;
    private Author author;

    public Book() {

    }

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    public Book(Book book) {
        this.title = book.title;
        this.author = new Author(book.getAuthor().getFirstName(), book.getAuthor().getLastName());
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void show() {
        System.out.println("Title : " + this.getTitle() + ", Author : " + this.getAuthor());
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return new Book(this);
    }
}
