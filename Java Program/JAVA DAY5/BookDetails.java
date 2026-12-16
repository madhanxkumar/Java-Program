abstract class LibraryItem {
    int id;
    String title;
    int year;

    static int count = 0;

    LibraryItem() {
        id = 0;
        title = "Not Available";
        year = 0;
        count++;
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem(LibraryItem item) {
        this.id = item.id;
        this.title = item.title;
        this.year = item.year;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    abstract double lateFee(int days);

    abstract boolean canBorrow();
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        super(b);
        author = b.author;
        pages = b.pages;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    double lateFee(int days) {
        return days * 2;
    }

    boolean canBorrow() {
        return true;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        isRestricted = restricted;
    }

    ReferenceBook(ReferenceBook r) {
        super(r);
        edition = r.edition;
        isRestricted = r.isRestricted;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    boolean canBorrow() {
        return !isRestricted;
    }

    double lateFee(int days) {
        if (!canBorrow()) {
            return 0;
        }

        return super.lateFee(days);
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Unknown";
    }

    Magazine(int id, String title, int year,
             int issue, String publisher) {

        super(id, title, year);
        issueNumber = issue;
        this.publisher = publisher;
    }

    Magazine(Magazine m) {
        super(m);
        issueNumber = m.issueNumber;
        publisher = m.publisher;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    double lateFee(int days) {
        return days * 1;
    }

    boolean canBorrow() {
        return true;
    }
}

public class BookDetails {
    public static void main(String[] args) {

        Book b1 = new Book(
            101, "Java Programming", 2025,
            "James", 400
        );

        ReferenceBook r1 = new ReferenceBook(
            102, "Computer Science", 2024,
            "Robert", 500, 3, true
        );

        Magazine m1 = new Magazine(
            103, "Technology Today", 2026,
            10, "Tech Publications"
        );

        // Placeholder object
        Book b2 = new Book();

        // Copy object
        Book b3 = new Book(b1);

        LibraryItem items[] = {b1, r1, m1, b2, b3};

        System.out.println("LIBRARY REPORT");

        for (int i = 0; i < items.length; i++) {

            System.out.println("\n------------------");

            items[i].display();

            if (items[i].canBorrow()) {
                System.out.println("Late Fee: Rs." +
                                   items[i].lateFee(5));
            } else {
                System.out.println("Cannot Borrow Reference Book");
                System.out.println("Late Fee: Rs.0");
            }
        }

        System.out.println("\nTotal Library Items Created: " +
                           LibraryItem.count);
    }
}
