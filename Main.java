
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        library.loadBooks();

        while (true) {

            System.out.println("\n==================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Exit");
            System.out.println("4. Search Book");
            System.out.println("5. Update Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Borrow Book");
            System.out.println("8. Return Book");
            System.out.println("9. Save Books");

            System.out.print("\nEnter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input!");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter book ID: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID!");
                        scanner.nextLine();
                        break;
                    }

                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();

                    Book book = new Book(id, title, author);
                    library.addBook(book);

                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                case 4:
                    System.out.print("Enter book ID to search: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID!");
                        scanner.nextLine();
                        break;
                    }
                    int searchId = scanner.nextInt();
                    scanner.nextLine();
                    library.searchBook(searchId);
                    break;

case 5:
    System.out.print("Enter book ID to update: ");

    if (!scanner.hasNextInt()) {
        System.out.println("Invalid ID!");
        scanner.nextLine();
        break;
    }

    int updateID = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Enter new title: ");
    String newTitle = scanner.nextLine();

    System.out.print("Enter new author: ");
    String newAuthor = scanner.nextLine();

    library.updateBook(updateID, newTitle, newAuthor);

    break;

case 6:
    System.out.print("Enter book ID to delete: ");

    if (!scanner.hasNextInt()) {
        System.out.println("Invalid ID!");
        scanner.nextLine();
        break;
    }

    int deleteID = scanner.nextInt();
    scanner.nextLine();

    library.deleteBook(deleteID);

    break;

case 7:
    System.out.print("Enter book ID to borrow: ");

    if (!scanner.hasNextInt()) {
        System.out.println("Invalid ID!");
        scanner.nextLine();
        break;
    }

    int borrowID = scanner.nextInt();
    scanner.nextLine();

    library.borrowBook(borrowID);

    break;

case 8:
    System.out.print("Enter book ID to return: ");

    if (!scanner.hasNextInt()) {
        System.out.println("Invalid ID!");
        scanner.nextLine();
        break;
    }

    int returnID = scanner.nextInt();
    scanner.nextLine();

    library.returnBook(returnID);

    break;

// Save books
case 9:
    library.saveBooks();
    break;









                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
