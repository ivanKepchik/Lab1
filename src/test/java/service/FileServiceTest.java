package service;

import model.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FileServiceTest {

    @TempDir
    Path tempDir;

    @Test
    void testExportBooks_WithMockedObjects() throws IOException {
        FileService fileService = new FileService();
        File tempFile = tempDir.resolve("test_export.csv").toFile();

        Book mockBook1 = mock(Book.class);
        when(mockBook1.getId()).thenReturn("1");
        when(mockBook1.getTitle()).thenReturn("Zebra Book");
        when(mockBook1.getAuthor()).thenReturn("Author A");

        Book mockBook2 = mock(Book.class);
        when(mockBook2.getId()).thenReturn("2");
        when(mockBook2.getTitle()).thenReturn("Apple Book");
        when(mockBook2.getAuthor()).thenReturn("Author B");

        List<Book> booksToExport = Arrays.asList(mockBook1, mockBook2);

        fileService.exportBooksToCSV(booksToExport, tempFile.getAbsolutePath());

        assertTrue(tempFile.exists());
        assertTrue(tempFile.length() > 0);

        verify(mockBook1, atLeastOnce()).getTitle();
        verify(mockBook2, atLeastOnce()).getTitle();
    }

    @Test
    void testImportBooks_Success() throws IOException {
        FileService fileService = new FileService();
        File tempFile = tempDir.resolve("test_import.csv").toFile();

        Book mockBook = mock(Book.class);
        when(mockBook.getId()).thenReturn("100");
        when(mockBook.getTitle()).thenReturn("Mocked Title");
        when(mockBook.getAuthor()).thenReturn("Mocked Author");

        fileService.exportBooksToCSV(Arrays.asList(mockBook), tempFile.getAbsolutePath());

        List<Book> importedBooks = fileService.importBooksFromCSV(tempFile.getAbsolutePath());

        assertEquals(1, importedBooks.size());
        assertEquals("100", importedBooks.get(0).getId());
        assertEquals("Mocked Title", importedBooks.get(0).getTitle());
    }
}