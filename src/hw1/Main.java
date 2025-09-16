package hw1;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Создаём книги
        Book b1 = new Book("Преступление и наказание", "Ф. Достоевский", "1111", 3);
        Book b2 = new Book("Война и мир", "Л. Толстой", "2222", 2);
        Book b3 = new Book("Мастер и Маргарита", "М. Булгаков", "3333", 1);

        // Добавляем книги
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        library.showBooks();

        // Создаём читателей
        Reader r1 = new Reader("Анна", 1);
        Reader r2 = new Reader("Иван", 2);

        // Регистрируем
        library.registerReader(r1);
        library.registerReader(r2);

        // Выдаём книги
        library.lendBook("1111", r1); // Анна берёт "Преступление и наказание"
        library.lendBook("3333", r2); // Иван берёт "Мастер и Маргарита"

        library.showBooks();

        // Возврат
        library.returnBook("1111", r1);
        library.showBooks();

        // Удаление книги
        library.removeBook(b2);

        // Удаление читателя
        library.removeReader(r2);
    }
}
