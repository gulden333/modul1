package hw1;
import java.util.*;
class Reader {
    private String name;
    private int id;
    private List<Book> borrowedBooks = new ArrayList<>();

    public Reader(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        return "Читатель: " + name + " (ID: " + id + ")";
    }
}
