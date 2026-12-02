import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("Enter your choice:\n1 to Add Book\n2 to Display Book\n3 to Search Book\n4 to Delete Book\n5 to Update Book\n6 to Exit\n");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.println("Enter Book ID: ");
                    int bookid = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.println("Enter Book Author: ");
                    String author = sc.nextLine();
                    Book b = new Book(bookid, title, author);
                    books.add(b);
                    System.out.println("Book added successfully");
                    break;
                case 2:
                    for(Book book:books) {
                        System.out.println("Book ID: "+book.id);
                        System.out.println("Book Title: "+book.title);
                        System.out.println("Book Author: "+book.author);
                    }
                    break;
                case 3:
                    System.out.println("Enter Book ID to search for: ");
                    int s = sc.nextInt();
                    boolean found = false;
                    for(Book book:books) {
                        if(book.id == s) {
                            System.out.println("Book Found.");
                            System.out.println("Book ID: "+book.id);
                            System.out.println("Book Title: "+book.title);
                            System.out.println("Book Author: "+book.author);
                            found = true;
                            break;
                        }
                    }
                    if(found == false) {
                        System.out.println("Book Not Found.");
                    }
                    break;
                case 4:
                    System.out.println("Enter the Book ID for the book to be deleted: ");
                    int r = sc.nextInt();
                    boolean deleted = false;
                    for(Book book:books) {
                        if(book.id == r) {
                            books.remove(book);
                            System.out.println("Book Deleted.");
                            deleted = true;
                            break;
                        }
                    }
                    if(deleted == false) {
                        System.out.println("Book not found.");
                    }
                    break;
                case 5:
                    System.out.println("Enter the Book ID for the book to be updated: ");
                    int u = sc.nextInt();
                    boolean updated = false;
                    for(Book book:books) {
                        if(book.id == u) {
                            System.out.println("Enter the updated book id:");
                            int newb = sc.nextInt();
                            sc.nextLine(); // Consume the newline character
                            System.out.println("Enter the updated title:");
                            String newt = sc.nextLine();
                            System.out.println("Enter the updated author:");
                            String newa = sc.nextLine();
                            Book b1 = new Book(newb, newt, newa);
                            books.set(books.indexOf(book), b1);
                            System.out.println("Book Updated");
                            updated = true;
                            break;
                        }
                    }
                    if(updated == false) {
                        System.out.println("Book not found.");
                    }
                    break;
            }
        } while(choice != 6);
        sc.close();
    }
}
