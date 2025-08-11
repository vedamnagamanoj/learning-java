package app;

import service.Library;

import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        int choice;

        while(true) {
            System.out.println("\n==== Library Management System ====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book by Title");
            System.out.println("6. Search Book by Author");
            System.out.println("7. Display All Books");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.println("Enter title: ");
                    String title = sc.nextLine();
                    System.out.println("Enter author: ");
                    String author = sc.nextLine();
                    library.addBook(title, author);
                    break;
                case 2:
                    System.out.print("Enter title of the book to remove: ");
                    library.removeBook(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Enter title of the book to borrow: ");
                    library.borrowBook(sc.nextLine());
                    break;
                case 4:
                    System.out.print("Enter title of the book to return: ");
                    library.returnBook(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Enter title to search: ");
                    library.searchByTitle(sc.nextLine());
                    break;
                case 6:
                    System.out.print("Enter author to search: ");
                    library.searchByAuthor(sc.nextLine());
                    break;
                case 7:
                    library.displayAllBooks();
                    break;
                case 8:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again");
            }
        }
    }
}
