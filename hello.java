import java.util.ArrayList;

class Book {
    String title;

    Book(String title) {
        this.title = title;
    }
}

class Member {
    String name;
    ArrayList<Book> borrowedBooks;

    Member(String name) {
        this.name = name;
        borrowedBooks = new ArrayList<>(); // ✅ Fixed: only this line is needed
    }

    // Method to borrow a book
    void borrowBook(Book book) {
        borrowedBooks.add(book);
        System.out.println(name + " borrowed: " + book.title);
    }

    // Method to count how many books are borrowed
    int countBorrowedBooks() {
        return borrowedBooks.size();
    }
}

public class hello {
    public static void main(String[] args) {
        // Create Books
        Book b1 = new Book("Java Programming");
        Book b2 = new Book("Data Structures");
        Book b3 = new Book("Operating Systems");

        // Create Members
        Member m1 = new Member("Alice");
        Member m2 = new Member("Bob");

        // Borrowing books
        m1.borrowBook(b1);
        m1.borrowBook(b2);
        m2.borrowBook(b3);

        // Display borrowed books count
        System.out.println("\n--- Borrowed Books Count ---");
        System.out.println(m1.name + " has borrowed " + m1.countBorrowedBooks() + " books.");
        System.out.println(m2.name + " has borrowed " + m2.countBorrowedBooks() + " books.");
    }
}
