package hw1;

import java.util.*;

// ===== Класс Книга =====
class Book {
    private String title;
    private String author;
    private String isbn;
    private int copies; // количество экземпляров

    public Book(String title, String author, String isbn, int copies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.copies = copies;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getCopies() { return copies; }

    public void addCopies(int n) { copies += n; }
    public void removeCopies(int n) {
        if (copies >= n) copies -= n;
    }

    public boolean isAvailable() {
        return copies > 0;
    }

    public void borrowBook() {
        if (isAvailable()) {
            copies--;
        } else {
            System.out.println("Нет доступных экземпляров книги: " + title);
        }
    }

    public void returnBook() {
        copies++;
    }

    @Override
    public String toString() {
        return "\"" + title + "\" (" + author + "), ISBN: " + isbn + ", доступно: " + copies;
    }
}
