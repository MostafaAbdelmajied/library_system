public abstract class BookDecorator implements BookInterface {
    protected final BookInterface delegate;

    protected BookDecorator(BookInterface delegate) {
        this.delegate = delegate;
    }

    @Override
    public String getTitle() {
        return delegate.getTitle();
    }

    @Override
    public String getAuthor() {
        return delegate.getAuthor();
    }

    @Override
    public int getYear() {
        return delegate.getYear();
    }

    @Override
    public boolean isAvailable() {
        return delegate.isAvailable();
    }

    @Override
    public boolean isBorrowable() {
        return delegate.isBorrowable();
    }

    @Override
    public int getBorrowDurationDays() {
        return delegate.getBorrowDurationDays();
    }

    @Override
    public boolean borrowBook(User user) {
        return delegate.borrowBook(user);
    }

    @Override
    public void returnBook() {
        delegate.returnBook();
    }

    @Override
    public void addAvailabilityObserver(AvailabilityObserver observer) {
        delegate.addAvailabilityObserver(observer);
    }

    @Override
    public String getDescription() {
        return delegate.getDescription();
    }
}
