import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library myLibrary = new Library();


        myLibrary.addBook(new Book("Introduction to Algorithms", "Cormen et al"));
        myLibrary.addBook(new Book("Clean Code", "Robert C. Martin"));
        myLibrary.addBook(new Book("Code Complete", "Steve McConnell"));
        System.out.println(); // Add a newline for better initial layout

        boolean running = true;
        while (running) {

            System.out.println("\nLibrary Menu:");
            System.out.println("1. Add a new book");
            System.out.println("2. Find a book by title");
            System.out.println("3. Display all books");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter the book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter the book author: ");
                    String author = scanner.nextLine();
                    myLibrary.addBook(new Book(title, author));
                    break;

                case "2":
                    System.out.print("Enter the title of the book to find: ");
                    String searchTitle = scanner.nextLine();
                    Book foundBook = myLibrary.findBookByTitle(searchTitle);
                    if (foundBook != null) {
                        System.out.println("Found book: " + foundBook);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case "3":
                    myLibrary.displayAllBooks();
                    break;

                case "4":
                    running = false;
                    System.out.println("Exiting the library system. Thank You! 👋");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                    break;
            }
        }

        scanner.close();
    }
}