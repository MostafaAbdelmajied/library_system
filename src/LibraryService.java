import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class LibraryService {
    private static final LibraryService INSTANCE = new LibraryService();

    private final Map<String, BookInterface> books = new LinkedHashMap<>();

    private LibraryService() {
    }

    public static LibraryService getInstance() {
        return INSTANCE;
    }

    public void addBook(BookInterface book) {
        books.put(normalize(book.getTitle()), book);
        System.out.println("Added: " + book.getDescription());
    }

    public BookInterface findBook(String title) {
        return books.get(normalize(title));
    }

    public boolean borrowBook(String title, User user) {
        BookInterface book = findBook(title);
        if (book == null) {
            System.out.println("Book not found: " + title);
            return false;
        }
        return book.borrowBook(user);
    }

    public void returnBook(String title) {
        BookInterface book = findBook(title);
        if (book == null) {
            System.out.println("Book not found: " + title);
            return;
        }
        book.returnBook();
    }

    public void reserveBook(String title, User user) {
        BookInterface book = findBook(title);
        if (book == null) {
            System.out.println("Book not found: " + title);
            return;
        }
        book.addAvailabilityObserver(user);
        System.out.println(user.getName() + " was added to the reservation list for " + book.getTitle() + ".");
    }

    public Collection<BookInterface> getAllBooks() {
        return books.values();
    }

    private String normalize(String title) {
        return title.trim().toLowerCase();
    }
}
