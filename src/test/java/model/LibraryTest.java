package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {
    private Library library;
    private Book book1;
    private Book book2;
    private Reader reader1;

    @BeforeEach
    void setUp() {
        library = new Library();
        book1 = new Book("B1", "Основи Java", "Герберт Шилдт");
        book2 = new Book("B2", "Чистий код", "Роберт Мартін");
        reader1 = new Reader("R1", "Biloshitsky Ivan");
    }

    @Test
    void testAddBook_Success() {
        library.addBook(book1);
        assertEquals(1, library.getAllBooks().size());
        assertEquals(book1, library.getBook("B1"));
    }

    @Test
    void testAddBook_DuplicateThrowsException() {
        library.addBook(book1);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            library.addBook(new Book("B1", "Інша Назва", "Інший Автор"));
        });
        assertTrue(exception.getMessage().contains("вже існує"));
    }

    @Test
    void testAddReader_Success() {
        library.addReader(reader1);
        assertEquals(1, library.getAllReaders().size());
    }

    @Test
    void testBorrowBook_Success() {
        library.addBook(book1);
        library.addReader(reader1);
        library.borrowBook("B1", "R1");

        List<Book> available = library.getAvailableBooks();
        assertTrue(available.isEmpty());
    }

    @Test
    void testBorrowBook_AlreadyBorrowedThrowsException() {
        library.addBook(book1);
        library.addReader(reader1);
        Reader reader2 = new Reader("R2", "Олег");
        library.addReader(reader2);

        library.borrowBook("B1", "R1");

        assertThrows(IllegalStateException.class, () -> {
            library.borrowBook("B1", "R2");
        });
    }

    @Test
    void testReturnBook_Success() {
        library.addBook(book1);
        library.addReader(reader1);
        library.borrowBook("B1", "R1");

        library.returnBook("B1");
        assertEquals(1, library.getAvailableBooks().size());
    }

    @Test
    void testReturnBook_NotBorrowedThrowsException() {
        library.addBook(book1);

        assertThrows(IllegalStateException.class, () -> {
            library.returnBook("B1");
        });
    }

    @Test
    void testRemoveReader_WithBorrowedBooksThrowsException() {
        library.addBook(book1);
        library.addReader(reader1);
        library.borrowBook("B1", "R1");

        assertThrows(IllegalStateException.class, () -> {
            library.removeReader("R1");
        });
    }
}