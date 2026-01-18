// Base class
class LibraryItem {
    String title;
    boolean isCheckedOut = false;

    LibraryItem(String title) {
        this.title = title;
    }

    void checkOut() {
        isCheckedOut = true;
        System.out.println(title + " checked out.");
    }

    void returnItem() {
        isCheckedOut = false;
        System.out.println(title + " returned.");
    }
}

// Subclasses
class Book extends LibraryItem {
    Book(String title) { super(title); }
}

class DVD extends LibraryItem {
    DVD(String title) { super(title); }
}

// Main class
public class LibraryTest {
    public static void main(String[] args) {
        Book book = new Book("Java");
        book.checkOut();
        book.returnItem();

        DVD dvd = new DVD("Codder");
        dvd.checkOut();
        dvd.returnItem();
    }
}
