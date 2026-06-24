package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Display Available Books");
            System.out.println("4. Search Book By ID");
            System.out.println("5. Search Book By Title");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Remove Book");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Book Type: ");
                    String bookType = sc.nextLine();

                    Book book = new Book(id, title, author, bookType);

                    library.addBook(book);
                    break;

                case 2:

                    library.displayBooks();
                    break;

                case 3:

                    library.displayAvailableBooks();
                    break;

                case 4:

                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    Book foundBook = library.searchBookById(searchId);

                    if (foundBook != null) {
                        foundBook.displayBookInfo();
                    } else {
                        System.out.println("Book Not Found");
                    }

                    break;

                case 5:

                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String searchTitle = sc.nextLine();

                    Book foundTitleBook =
                            library.searchBookByTitle(searchTitle);

                    if (foundTitleBook != null) {
                        foundTitleBook.displayBookInfo();
                    } else {
                        System.out.println("Book Not Found");
                    }

                    break;

                case 6:

                    System.out.print("Enter Book ID: ");
                    int issueId = sc.nextInt();

                    library.issueBook(issueId);
                    break;

                case 7:

                    System.out.print("Enter Book ID: ");
                    int returnId = sc.nextInt();

                    library.returnBook(returnId);
                    break;

                case 8:

                    System.out.print("Enter Book ID: ");
                    int removeId = sc.nextInt();

                    library.removeBook(removeId);
                    break;

                case 9:

                    System.out.println("Thank You For Using Library Management System!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}