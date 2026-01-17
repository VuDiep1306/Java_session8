package exercise06;

import java.util.List;

public interface IBookManager {
    void addBook(Book book);
    void removeBook(String isbn);
    void displayBooks();
}
