package org.example;

import model.Book;
import model.Library;
import model.Reader;
import service.FileService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        FileService fileService = new FileService();
        Scanner scanner = new Scanner(System.in);

        library.addBook(new Book("1", "Основи Java", "Герберт Шилдт"));
        library.addBook(new Book("2", "Чистий код", "Роберт Мартін"));
        library.addReader(new Reader("100", "Іван Білошицький"));

        while (true) {
            System.out.println("\n=== СИСТЕМА УПРАВЛІННЯ БІБЛІОТЕКОЮ ===");
            System.out.println("1. Додати нову книгу");
            System.out.println("2. Додати нового читача");
            System.out.println("3. Видати книгу читачу");
            System.out.println("4. Повернути книгу в бібліотеку");
            System.out.println("5. Показати всі доступні книги");
            System.out.println("6. Експортувати всі книги у CSV файл");
            System.out.println("0. Вийти з програми");
            System.out.print("Оберіть дію: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Введіть ID книги: ");
                        String bookId = scanner.nextLine();
                        System.out.print("Введіть назву книги: ");
                        String title = scanner.nextLine();
                        System.out.print("Введіть автора: ");
                        String author = scanner.nextLine();
                        library.addBook(new Book(bookId, title, author));
                        System.out.println("✅ Книгу успішно додано!");
                        break;
                    case "2":
                        System.out.print("Введіть номер читацького квитка: ");
                        String readerId = scanner.nextLine();
                        System.out.print("Введіть ім'я читача: ");
                        String name = scanner.nextLine();
                        library.addReader(new Reader(readerId, name));
                        System.out.println("✅ Читача успішно зареєстровано!");
                        break;
                    case "3":
                        System.out.print("Введіть ID книги для видачі: ");
                        String bId = scanner.nextLine();
                        System.out.print("Введіть номер читацького квитка: ");
                        String rId = scanner.nextLine();
                        library.borrowBook(bId, rId);
                        System.out.println("✅ Книгу успішно видано!");
                        break;
                    case "4":
                        System.out.print("Введіть ID книги для повернення: ");
                        String returnId = scanner.nextLine();
                        library.returnBook(returnId);
                        System.out.println("✅ Книгу успішно повернуто!");
                        break;
                    case "5":
                        System.out.println("\n--- Доступні книги ---");
                        for (Book book : library.getAvailableBooks()) {
                            System.out.println(book);
                        }
                        break;
                    case "6":
                        System.out.print("Введіть назву файлу (наприклад, books.csv): ");
                        String fileName = scanner.nextLine();
                        fileService.exportBooksToCSV(library.getAllBooks(), fileName);
                        System.out.println("✅ Експорт успішно завершено у файл: " + fileName);
                        break;
                    case "0":
                        System.out.println("До побачення!");
                        return;
                    default:
                        System.out.println("❌ Невідома опція, спробуйте ще раз.");
                }
            } catch (Exception e) {
                System.out.println("❌ ПОМИЛКА: " + e.getMessage());
            }
        }
    }
}