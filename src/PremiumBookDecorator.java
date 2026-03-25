public class PremiumBookDecorator extends BookDecorator {
    private static final int EXTRA_BORROW_DAYS = 10;

    public PremiumBookDecorator(BookInterface delegate) {
        super(delegate);
    }

    @Override
    public int getBorrowDurationDays() {
        return delegate.getBorrowDurationDays() + EXTRA_BORROW_DAYS;
    }

    @Override
    public boolean borrowBook(User user) {
        boolean borrowed = delegate.borrowBook(user);
        if (borrowed) {
            System.out.println("Premium extension applied. " + getTitle() + " now allows up to " + getBorrowDurationDays() + " days.");
        }
        return borrowed;
    }

    @Override
    public String getDescription() {
        return delegate.getDescription() + " [Premium +10 days]";
    }
}
