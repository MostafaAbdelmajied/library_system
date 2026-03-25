public class BorrowRequest {
    private final User user;
    private final BookInterface book;
    private final int requestedDays;

    public BorrowRequest(User user, BookInterface book, int requestedDays) {
        this.user = user;
        this.book = book;
        this.requestedDays = requestedDays;
    }

    public User getUser() {
        return user;
    }

    public BookInterface getBook() {
        return book;
    }

    public int getRequestedDays() {
        return requestedDays;
    }
}
