public interface BookInterface {
    String getTitle();
    String getAuthor();
    int getYear();
    boolean isAvailable();
    boolean isBorrowable();
    int getBorrowDurationDays();
    boolean borrowBook(User user);
    void returnBook();
    void addAvailabilityObserver(AvailabilityObserver observer);
    String getDescription();
}
