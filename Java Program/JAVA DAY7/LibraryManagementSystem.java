class Library {
    static int totalBooks = 0;

    static {
        System.out.println("Library System Ready");
    }
}

class Book extends Library {
    String isbn;
    String title;
    String author;

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;

        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    static void displayTotalBooks() {
        System.out.println("Total Books: " + totalBooks);
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {

        Book b1 = new Book("101", "Java", "James");
        Book b2 = new Book("102", "Python", "Guido");
        Book b3 = new Book("103", "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        Book.displayTotalBooks();
    }
}