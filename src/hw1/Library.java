package hw1;
import java.util.*;

class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    // Добавление/удаление книг
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Книга добавлена: " + book);
    }

    public void removeBook(Book book) {
        books.remove(book);
        System.out.println("Книга удалена: " + book);
    }

    // Регистрация/удаление читателей
    public void registerReader(Reader reader) {
        readers.add(reader);
        System.out.println("Зарегистрирован " + reader);
    }

    public void removeReader(Reader reader) {
        readers.remove(reader);
        System.out.println("Удалён " + reader);
    }

    // Выдача книги
    public void lendBook(String isbn, Reader reader) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn) && b.isAvailable()) {
                b.borrowBook();
                reader.borrowBook(b);
                System.out.println(reader.getName() + " взял книгу: " + b.getTitle());
                return;
            }
        }
        System.out.println("Книга с ISBN " + isbn + " недоступна для выдачи.");
    }

    // Возврат книги
    public void returnBook(String isbn, Reader reader) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                b.returnBook();
                reader.returnBook(b);
                System.out.println(reader.getName() + " вернул книгу: " + b.getTitle());
                return;
            }
        }
        System.out.println("Книга с ISBN " + isbn + " не найдена.");
    }

    // Показать все книги
    public void showBooks() {
        System.out.println("Список книг в библиотеке:");
        for (Book b : books) {
            System.out.println(" - " + b);
        }
    }
}