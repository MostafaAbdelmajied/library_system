public class BookFactory {
    public BookInterface createBook(
            BookType type,
            String title,
            String author,
            int year,
            boolean borrowable,
            boolean premiumBorrowDuration,
            boolean premiumAccessEBook
    ) {
        BookInterface createdBook;

        switch (type) {
            case EBOOK:
                EBook ebook = new EBook(title, author, year, borrowable);
                createdBook = premiumAccessEBook ? new PremiumEBookProxy(ebook) : ebook;
                break;
            case HISTORICAL:
                createdBook = new HistoricalBook(title, author, year);
                break;
            case PHYSICAL:
            default:
                createdBook = new PhysicalBook(title, author, year, borrowable);
                break;
        }

        if (premiumBorrowDuration) {
            createdBook = new PremiumBookDecorator(createdBook);
        }

        return createdBook;
    }
}
