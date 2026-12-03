
import java.util.ArrayList;
import java.io.*;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    // Add a book
    public void addBook(Book book) {

        for (Book existing : books) {
            if (existing.getId() == book.getId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Display all books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books found!");
            return;
        }

        for (Book book : books) {
            System.out.println("--------------------");
            System.out.println("ID: " + book.getId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Available: " + book.isAvailable());
        }
    }

// Search for a book by ID
public void searchBook(int id) {

    for (Book book : books) {

        if (book.getId() == id) {

            System.out.println("Book found!");
            System.out.println("ID: " + book.getId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Available: " + book.isAvailable());

            return;
        }
    }

    System.out.println("Book not found!");
}

// Update a book
public void updateBook(int id, String title, String author) {

    for (Book book : books) {

        if (book.getId() == id) {

            book.setTitle(title);
            book.setAuthor(author);

            System.out.println("Book updated successfully!");
            return;
        }
    }

    System.out.println("Book not found!");
}

// Delete a book
public void deleteBook(int id) {

    for (int i = 0; i < books.size(); i++) {

        if (books.get(i).getId() == id) {

            books.remove(i);

            System.out.println("Book deleted successfully!");
            return;
        }
    }

    System.out.println("Book not found!");
}

// Borrow a book
public void borrowBook(int id) {

    for (Book book : books) {

        if (book.getId() == id) {

            if (book.isAvailable()) {

                book.setAvailable(false);

                System.out.println("Book borrowed successfully!");

            } else {

                System.out.println("Book is already borrowed!");
            }

            return;
        }
    }

    System.out.println("Book not found!");
}

// Return a book
public void returnBook(int id) {

    for (Book book : books) {

        if (book.getId() == id) {

            if (!book.isAvailable()) {

                book.setAvailable(true);

                System.out.println("Book returned successfully!");

            } else {

                System.out.println("Book is not borrowed!");
            }

            return;
        }
    }

    System.out.println("Book not found!");
}

// Save books to a file
public void saveBooks() {

    try (BufferedWriter writer =
            new BufferedWriter(new FileWriter("books.txt"))) {

        for (Book book : books) {

            writer.write(String.valueOf(book.getId()));
            writer.newLine();

            writer.write(book.getTitle());
            writer.newLine();

            writer.write(book.getAuthor());
            writer.newLine();

            writer.write(String.valueOf(book.isAvailable()));
            writer.newLine();
        }

        System.out.println("Books saved successfully!");

    } catch (IOException e) {

        System.out.println("Error saving books!");
    }
}

// Load books from a file
public void loadBooks() {

    try (BufferedReader reader =
            new BufferedReader(new FileReader("books.txt"))) {

        String line;

        while ((line = reader.readLine()) != null) {

            int id = Integer.parseInt(line);

            String title = reader.readLine();
            String author = reader.readLine();
            String status = reader.readLine();

            if (title == null || author == null ||
                status == null) {
                System.out.println("Incomplete book data!");
                break;
            }

            boolean available = Boolean.parseBoolean(status);

            Book book = new Book(id, title, author);
            book.setAvailable(available);

            books.add(book);
        }

        System.out.println(books.size() +
                " book(s) loaded successfully!");

    } catch (FileNotFoundException e) {

        System.out.println("No saved books found.");

    } catch (IOException | NumberFormatException e) {

        System.out.println("Error loading books!");
    }
}




}
