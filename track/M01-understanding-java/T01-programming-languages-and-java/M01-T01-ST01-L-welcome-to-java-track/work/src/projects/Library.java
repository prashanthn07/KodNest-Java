package Projects;

public class Library {
    String bookName;
    String author;
    double price;

    Library(String bookName, String author, double price) {
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args) {
        Library l1 = new Library("Java", "James", 500);
        Library l2 = new Library("Python", "Guido", 400);

        l1.display();
        l2.display();
    }
}
