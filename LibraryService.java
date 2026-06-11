package service;

import model.book;
import model.reader;
import model.borrowRecord;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibraryService {

    private List<book> books = new ArrayList<>();
    private List<reader> readers = new ArrayList<>();
    private List<borrowRecord> records = new ArrayList<>();

    private Map<Integer, book> bookMap = new HashMap<>();
    private Map<Integer, reader> readerMap = new HashMap<>();

    public void addBook(book book) {
        books.add(book);
        bookMap.put(book.getId(), book);
        System.out.println("Book added successfully!");
    }

    public void addReader(reader reader) {
        readers.add(reader);
        readerMap.put(reader.getId(), reader);
        System.out.println("Reader added successfully!");
    }

    public void borrowBook(int readerId, int bookId) {

        reader reader = readerMap.get(readerId);
        book book = bookMap.get(bookId);

        if (reader == null) {
            System.out.println("Reader not found!");
            return;
        }

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already borrowed!");
            return;
        }

        book.setAvailable(false);

        reader.setTotalBorrowed(reader.getTotalBorrowed() + 1);

        borrowRecord record =
                new borrowRecord(bookId, readerId,
                        java.time.LocalDate.now().toString(),
                        null);

        records.add(record);

        System.out.println("Book issued successfully!");
    }

    public void returnBook(int readerId, int bookId) {

        book book = bookMap.get(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        for (borrowRecord record : records) {

            if (record.getBookId() == bookId
                    && record.getReaderId() == readerId
                    && record.getReturnDate() == null) {

                record.setReturnDate(
                        java.time.LocalDate.now().toString());

                book.setAvailable(true);

                System.out.println("Book returned successfully!");
                return;
            }
        }

        System.out.println("Borrow record not found!");
    }

    public void getReaderBooks(int readerId) {

        boolean found = false;

        for (borrowRecord record : records) {

            if (record.getReaderId() == readerId
                    && record.getReturnDate() == null) {

                book book = bookMap.get(record.getBookId());

                System.out.println(book);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found!");
        }
    }

    public void searchBook(String keyword) {

        boolean found = false;

        for (book book : books) {

            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {

                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found!");
        }
    }

    public void showAvailableBooks() {

        boolean found = false;

        for (book book : books) {

            if (book.isAvailable()) {

                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books!");
        }
    }

    public void topReaders() {

        List<reader> sorted = new ArrayList<>(readers);

        sorted.sort((a, b) -> b.getTotalBorrowed() - a.getTotalBorrowed());

        System.out.println("TOP-3 READERS:");

        for (int i = 0; i < sorted.size() && i < 3; i++) {

            reader r = sorted.get(i);

            System.out.println((i + 1) + ". " + r.getName()
                    + " - books taken: " + r.getTotalBorrowed());
        }
    }


}