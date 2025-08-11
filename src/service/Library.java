package service;

import java.util.*;
import model.Book;

public class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(String title, String author) {
        books.add(new Book(title, author));
        System.out.println("Book added successfully");
    }

    public void removeBook(String title) {
        Iterator<Book> iterator = books.iterator();
        boolean removed = false;

        while(iterator.hasNext()) {
            Book book = iterator.next();

            if (book.getTitle().equalsIgnoreCase(title)) {
                iterator.remove();
                removed = true;
                System.out.println("Book removed successfully");
                break;
            }
        }

        if (!removed) {
            System.out.println("Book not found");
        }
    }

    public void borrowBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed()) {
                book.borrow();
                System.out.println("Book borrowed successfully");
                return;
            }
        }

        System.out.println("Book not available or already borrowed");
    }

    public void returnBook(String title) {
        for (Book book: books) {
            if (book.getTitle().equalsIgnoreCase(title) && book.isBorrowed()) {
                book.returnBook();
                System.out.println("Book returned successfully");
                return;
            }
        }
        System.out.println("Book wasn't borrowed ");
    }

    public void searchByTitle(String title) {
        boolean found = false;

        for (Book book: books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No book found with that title");
        }
    }

    public void searchByAuthor(String author) {
        boolean found = false;

        for (Book book: books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found with that author");
        }
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the Library");
            return;
        }

        for (Book book: books) {
            System.out.println(book);
        }
    }
}
