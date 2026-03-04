package service;

import model.Book;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FileService {
    public void exportBooksToCSV(List<Book> books, String filePath) throws IOException {
        books.sort(Comparator.comparing(Book::getTitle));
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("id,title,author\n");
            for (Book book : books) {
                writer.write(book.getId() + "," + book.getTitle() + "," + book.getAuthor() + "\n");
            }
        }
    }

    public List<Book> importBooksFromCSV(String filePath) throws IOException {
        List<Book> importedBooks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    Book book = new Book(parts[0], parts[1], parts[2]);
                    importedBooks.add(book);
                }
            }
        }
        return importedBooks;
    }
}