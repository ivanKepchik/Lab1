package model;

import java.util.Objects;

public class Book {
    private String id;
    private String title;
    private String author;

    public Book(String id, String title, String author) {
        setId(id);
        setTitle(title);
        setAuthor(author);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Помилка: ID книги не може бути порожнім.");
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Помилка: Назва книги не може бути порожньою.");
        }
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().length() < 2) {
            throw new IllegalArgumentException("Помилка: Ім'я автора має містити хоча б 2 символи.");
        }
        this.author = author;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(id, book.id) &&
                Objects.equals(title, book.title) &&
                Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, author);
    }

    @Override
    public String toString() {
        return "Книга [ID: " + id + ", Назва: '" + title + "', Автор: '" + author + "']";
    }
}
