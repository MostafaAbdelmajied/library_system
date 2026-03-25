public class PremiumEBookProxy implements BookInterface {
    private final EBook ebook;

    public PremiumEBookProxy(EBook ebook) {
        this.ebook = ebook;
    }

    @Override
    public String getTitle() {
        return ebook.getTitle();
    }

    @Override
    public String getAuthor() {
        return ebook.getAuthor();
    }

    @Override
    public int getYear() {
        return ebook.getYear();
    }

    @Override
    public boolean isAvailable() {
        return ebook.isAvailable();
    }

    @Override
    public boolean isBorrowable() {
        return ebook.isBorrowable();
    }

    @Override
    public int getBorrowDurationDays() {
        return ebook.getBorrowDurationDays();
    }

    @Override
    public boolean borrowBook(User user) {
        if (!user.isPremium()) {
            System.out.println("Access denied. " + user.getName() + " needs premium access to borrow the e-book " + getTitle() + ".");
            return false;
        }
        return ebook.borrowBook(user);
    }

    @Override
    public void returnBook() {
        ebook.returnBook();
    }

    @Override
    public void addAvailabilityObserver(AvailabilityObserver observer) {
        ebook.addAvailabilityObserver(observer);
    }

    @Override
    public String getDescription() {
        return ebook.getDescription() + " [Premium Access]";
    }
}
