package main;

import model.book;
import model.reader;
import service.LibraryService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        LibraryService library = new LibraryService();

        while (true) {

            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Reader");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Reader Books");
            System.out.println("6. Search Book");
            System.out.println("7. Available Books");
            System.out.println("8. Top 3 Readers");
            System.out.println("0. Exit");

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Author: ");
                    String author = scanner.nextLine();

                    System.out.print("Year: ");
                    int year = scanner.nextInt();

                    book book = new book(bookId, title, author, year, true);

                    library.addBook(book);

                    break;

                case 2:

                    System.out.print("Reader ID: ");
                    int readerId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Phone: ");
                    String phone = scanner.nextLine();

                    reader reader = new reader(readerId, name, phone);

                    library.addReader(reader);

                    break;

                case 3:

                    System.out.print("Reader ID: ");
                    int borrowReaderId = scanner.nextInt();

                    System.out.print("Book ID: ");
                    int borrowBookId = scanner.nextInt();

                    library.borrowBook(borrowReaderId, borrowBookId);

                    break;

                case 4:

                    System.out.print("Reader ID: ");
                    int returnReaderId = scanner.nextInt();

                    System.out.print("Book ID: ");
                    int returnBookId = scanner.nextInt();

                    library.returnBook(returnReaderId, returnBookId);

                    break;

                case 5:

                    System.out.print("Reader ID: ");
                    int booksReaderId = scanner.nextInt();

                    library.getReaderBooks(booksReaderId);

                    break;

                case 6:

                    scanner.nextLine();

                    System.out.print("Enter title or author: ");
                    String keyword = scanner.nextLine();

                    library.searchBook(keyword);

                    break;

                case 7:

                    library.showAvailableBooks();

                    break;

                case 8:

                    library.topReaders();

                    break;

                case 0:

                    System.out.println("Goodbye!");
                    return;

                default:

                    System.out.println("Invalid option!");
            }
        }
    }
}
