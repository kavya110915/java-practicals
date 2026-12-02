import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n LIBRARY MANAGEMENT SYSTEM ");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Update Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                // ADD BOOK
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();  

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Book Author: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, title, author));

                    System.out.println("Book added successfully!");
                    break;

                
                case 2:
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        System.out.println("\n BOOK DETAILS ");

                        for (Book book : books) {
                            System.out.println("Book ID: " + book.id);
                            System.out.println("Book Title: " + book.title);
                            System.out.println("Book Author: " + book.author);
                            System.out.println("-----------------------");
                        }
                    }
                    break;

                
                case 3:
                    System.out.print("Enter Book ID to search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Book book : books) {
                        if (book.id == searchId) {
                            System.out.println("Book Found!");
                            System.out.println("Book ID: " + book.id);
                            System.out.println("Book Title: " + book.title);
                            System.out.println("Book Author: " + book.author);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Book not found.");
                    }
                    break;

                
                case 4:
                    System.out.print("Enter Book ID to delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for (Book book : books) {
                        if (book.id == deleteId) {
                            books.remove(book);
                            deleted = true;

                            System.out.println("Book deleted successfully!");
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Book not found.");
                    }
                    break;

                
                case 5:
                    System.out.print("Enter Book ID to update: ");
                    int updateId = sc.nextInt();

                    boolean updated = false;

                    for (Book book : books) {

                        if (book.id == updateId) {

                            System.out.print("Enter new Book Title: ");
                            String newTitle = sc.nextLine();
                            sc.nextLine();

                            System.out.print("Enter new Book Author: ");
                            String newAuthor = sc.nextLine();
                            

                            Book newBook =
                                    new Book(updateId, newTitle, newAuthor);

                            books.set(books.indexOf(book), newBook);

                            updated = true;

                            System.out.println("Book updated successfully!");
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Book not found.");
                    }
                    break;

                
                case 6:
                    System.out.println("Exiting Library Management System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}