package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private Map<String, Book> books;
    private Map<String, Reader> readers;
    private Map<String, String> borrowedBooks;

    public Library() {
        this.books = new HashMap<>();
        this.readers = new HashMap<>();
        this.borrowedBooks = new HashMap<>();
    }

    public void addBook(Book book) {
        if (book == null) throw new IllegalArgumentException("Книга не може бути null");
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Книга з ID " + book.getId() + " вже існує в бібліотеці");
        }
        books.put(book.getId(), book);
    }

    public Book getBook(String id) {
        return books.get(id);
    }

    public void removeBook(String id) {
        if (borrowedBooks.containsKey(id)) {
            throw new IllegalStateException("Не можна видалити книгу, яка зараз знаходиться на руках у читача!");
        }
        books.remove(id);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public void addReader(Reader reader) {
        if (reader == null) throw new IllegalArgumentException("Читач не може бути null");
        if (readers.containsKey(reader.getReaderId())) {
            throw new IllegalArgumentException("Читач з квитком " + reader.getReaderId() + " вже зареєстрований");
        }
        readers.put(reader.getReaderId(), reader);
    }

    public Reader getReader(String id) {
        return readers.get(id);
    }

    public void removeReader(String id) {
        if (borrowedBooks.containsValue(id)) {
            throw new IllegalStateException("Не можна видалити читача, який ще не повернув книги!");
        }
        readers.remove(id);
    }

    public List<Reader> getAllReaders() {
        return new ArrayList<>(readers.values());
    }

    public void borrowBook(String bookId, String readerId) {
        if (!books.containsKey(bookId)) throw new IllegalArgumentException("Книгу з таким ID не знайдено");
        if (!readers.containsKey(readerId)) throw new IllegalArgumentException("Читача з таким ID не знайдено");
        if (borrowedBooks.containsKey(bookId)) throw new IllegalStateException("На жаль, ця книга вже видана іншому читачу");

        borrowedBooks.put(bookId, readerId);
    }

    public void returnBook(String bookId) {
        if (!books.containsKey(bookId)) throw new IllegalArgumentException("Книгу з таким ID не знайдено");
        if (!borrowedBooks.containsKey(bookId)) throw new IllegalStateException("Ця книга зараз знаходиться в бібліотеці, її не можна повернути");

        borrowedBooks.remove(bookId);
    }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books.values()) {
            if (!borrowedBooks.containsKey(book.getId())) {
                available.add(book);
            }
        }
        return available;
    }
}