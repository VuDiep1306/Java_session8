package exercise06;

import java.util.ArrayList;
import java.util.List;

class BookManager implements IBookManager {
    private List<Book> books;
    public BookManager() {
        books = new ArrayList<>();
    }

    @Override
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Da them sach: " + book.getDetails());
    }

    @Override
    public void removeBook(String isbn) {
        for (int i = 0; i <books.size(); i++) {
            if (books.get(i).getIsbn().equals(isbn)) {
                books.remove(i);
                System.out.println("Da xoa sach voi ISBN: " + isbn);
                return;
            }
        }
        System.out.println("Khong tim thay sach voi ISBN: " + isbn);
    }

    @Override
    public void displayBooks() {
        if(books.isEmpty()) {
            System.out.println("Danh sach trong");
            return;
        }
        System.out.println("Danh sach: ");
        for(Book book : books) {
            System.out.println(book.getDetails());
        }
    }
}
