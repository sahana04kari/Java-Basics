class Book {
    String title;
    String author;
    static int totalBooks = 0;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    static void displayTotalBooks() {
        System.out.println("Total number of books: " + totalBooks);
    }
}

public class LibraryBookTracker {
    public static void main(String[] args) {
        new Book("1984", "George Orwell");
        new Book("To Kill a Mockingbird", "Harper Lee");
        Book.displayTotalBooks();
    }
}
