/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.task3;
import java.util.*;

// Book Class
class Book {
    private String id;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }

    public void issueBook() { isIssued = true; }
    public void returnBook() { isIssued = false; }

    @Override
    public String toString() {
        return id + " | " + title + " by " + author + (isIssued ? " [Issued]" : " [Available]");
    }
}

// User Class
class User {
    private String userId;
    private String name;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
}

// Library Class
class Library {
    private List<Book> books = new ArrayList<>();
    private Map<String, String> issuedBooks = new HashMap<>(); // bookId -> userId

    public void addBook(Book book) {
        books.add(book);
    }

    public void showBooks() {
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void issueBook(String bookId, User user) {
        for (Book b : books) {
            if (b.getId().equals(bookId) && !b.isIssued()) {
                b.issueBook();
                issuedBooks.put(bookId, user.getUserId());
                System.out.println("Book '" + b.getTitle() + "' issued to " + user.getName());
                return;
            }
        }
        System.out.println("Book not available or already issued!");
    }

    public void returnBook(String bookId, User user) {
        if (issuedBooks.containsKey(bookId) && issuedBooks.get(bookId).equals(user.getUserId())) {
            for (Book b : books) {
                if (b.getId().equals(bookId)) {
                    b.returnBook();
                    issuedBooks.remove(bookId);
                    System.out.println("Book '" + b.getTitle() + "' returned by " + user.getName());
                    return;
                }
            }
        }
        System.out.println("Invalid return attempt!");
    }
}

// Main Class
public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        // Adding sample books
        library.addBook(new Book("B1", "Java Programming", "James Gosling"));
        library.addBook(new Book("B2", "Clean Code", "Robert C. Martin"));
        library.addBook(new Book("B3", "Effective Java", "Joshua Bloch"));

        // Sample user
        User user1 = new User("U1", "Alice");

        int choice;
        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Show Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> library.showBooks();
                case 2 -> {
                    System.out.print("Enter Book ID to issue: ");
                    String bookId = sc.next();
                    library.issueBook(bookId, user1);
                }
                case 3 -> {
                    System.out.print("Enter Book ID to return: ");
                    String bookId = sc.next();
                    library.returnBook(bookId, user1);
                }
                case 4 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
