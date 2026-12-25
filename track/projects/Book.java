package track.projects;

import java.util.Scanner;

public class Book {
    private int bookId;
    private String bookName;
    private String author;
    private double price;

    // Parameterized constructor
    public Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    // Method to display book details
    public void displayDetails() {
        System.out.println("Book ID : " + bookId);
        System.out.println("Name    : " + bookName);
        System.out.println("Author  : " + author);
        System.out.println("Price   : ₹" + price);
        System.out.println("------------------------");
    }

    // Method to calculate total price of books
    public static double calculateTotalPrice(Book b1, Book b2, Book b3) {
        return b1.getPrice() + b2.getPrice() + b3.getPrice();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book[] books = new Book[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter details for Book " + (i + 1) + ":");
            System.out.print("Book ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Book Name: ");
            String name = sc.nextLine();

            System.out.print("Author: ");
            String author = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            books[i] = new Book(id, name, author, price);
            System.out.println();
        }

        System.out.println("=== Library Book Details ===");
        for (Book b : books) {
            b.displayDetails();
        }

        double total = Book.calculateTotalPrice(books[0], books[1], books[2]);
        System.out.println("Total Price of all 3 books: ₹" + total);

        sc.close();
    }
    
}
