import java.util.*;
import java.io.*;

class LibraryBook implements Serializable {
    int bookId;
    String bookName;
    boolean isIssued;

    LibraryBook(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.isIssued = false;
    }
}

public class SmartLibraryManager {

    static ArrayList<LibraryBook> bookList = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        loadLibraryData();
        int choice;

        do {
            System.out.println("\n===== SMART LIBRARY MANAGER =====");
            System.out.println("1. Add New Book Record");
            System.out.println("2. Display All Books");
            System.out.println("3. Issue Book to Student");
            System.out.println("4. Return Issued Book");
            System.out.println("5. Show Total Books Count");
            System.out.println("6. Exit Application");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {
                case 1 -> addNewBook();
                case 2 -> showAllBooks();
                case 3 -> issueBook();
                case 4 -> returnBook();
                case 5 -> showBookCount();
                case 6 -> saveLibraryData();
                default -> System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);
    }

    static void addNewBook() {
        System.out.print("Enter Book ID: ");
        int id = input.nextInt();
        input.nextLine();
        System.out.print("Enter Book Name: ");
        String name = input.nextLine();

        bookList.add(new LibraryBook(id, name));
        System.out.println("Book record added successfully!");
    }

    static void showAllBooks() {
        System.out.println("\n--- Library Book Records ---");
        for (LibraryBook b : bookList) {
            System.out.println("ID: " + b.bookId +
                    " | Name: " + b.bookName +
                    " | Issued: " + (b.isIssued ? "Yes" : "No"));
        }
    }

    static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = input.nextInt();

        for (LibraryBook b : bookList) {
            if (b.bookId == id && !b.isIssued) {
                b.isIssued = true;
                System.out.println("Book issued successfully.");
                return;
            }
        }
        System.out.println("Book not available or already issued.");
    }

    static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = input.nextInt();

        for (LibraryBook b : bookList) {
            if (b.bookId == id && b.isIssued) {
                b.isIssued = false;
                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("Invalid Book ID.");
    }

    static void showBookCount() {
        System.out.println("Total books in library: " + bookList.size());
    }

    static void saveLibraryData() {
        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream("library_data.dat"));
            out.writeObject(bookList);
            out.close();
            System.out.println("Library data saved. Exiting...");
        } catch (Exception e) {
            System.out.println("Error while saving data.");
        }
    }

    static void loadLibraryData() {
        try {
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream("library_data.dat"));
            bookList = (ArrayList<LibraryBook>) in.readObject();
            in.close();
        } catch (Exception e) {
            bookList = new ArrayList<>();
        }
    }
}
