import java.util.ArrayList;
import java.util.List;

public class Book implements BookInterface {
    private static final int DEFAULT_BORROW_DAYS = 14;

    private final String title;
    private final String author;
    private final int year;
    private final boolean borrowable;
    private boolean available;
    private final List<AvailabilityObserver> observers = new ArrayList<>();

    public Book(String title, String author, int year, boolean borrowable) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.borrowable = borrowable;
        this.available = true;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getAuthor() {
        return author;
    }

    @Override
    public int getYear() {
        return year;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public boolean isBorrowable() {
        return borrowable;
    }

    @Override
    public int getBorrowDurationDays() {
        return DEFAULT_BORROW_DAYS;
    }

    @Override
    public boolean borrowBook(User user) {
        if (!borrowable) {
            System.out.println(title + " is reference-only and cannot be borrowed.");
            return false;
        }

        if (!available) {
            System.out.println(title + " is currently unavailable.");
            return false;
        }

        available = false;
        System.out.println(user.getName() + " borrowed " + title + " for up to " + getBorrowDurationDays() + " days.");
        return true;
    }

    @Override
    public void returnBook() {
        if (available) {
            System.out.println(title + " is already available in the library.");
            return;
        }

        available = true;
        System.out.println(title + " has been returned.");
        notifyAvailabilityObservers();
    }

    @Override
    public void addAvailabilityObserver(AvailabilityObserver observer) {
        observers.add(observer);
    }

    private void notifyAvailabilityObservers() {
        List<AvailabilityObserver> snapshot = new ArrayList<>(observers);
        observers.clear();
        for (AvailabilityObserver observer : snapshot) {
            observer.onBookAvailable(this);
        }
    }

    @Override
    public String getDescription() {
        return String.format("%s by %s (%d)", title, author, year);
    }
}
