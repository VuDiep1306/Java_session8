package exercise06;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private int year;

    public Book(String title, String author, String isbn, int year) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.year = year;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getDetails() {
        return "Tieu de: " + title + ", Tac gia: " + author + ", ISBN: " + isbn + ", Nam: " + year;
    }
}
