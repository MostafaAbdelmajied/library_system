public class BorrowingFacade {
    private final LibraryService libraryService;
    private final ApprovalHandler approvalChain;
    private final ExternalBookJsonAdapter externalBookJsonAdapter;
    private final BookFactory bookFactory;

    public BorrowingFacade(
            LibraryService libraryService,
            ApprovalHandler approvalChain,
            ExternalBookJsonAdapter externalBookJsonAdapter,
            BookFactory bookFactory
    ) {
        this.libraryService = libraryService;
        this.approvalChain = approvalChain;
        this.externalBookJsonAdapter = externalBookJsonAdapter;
        this.bookFactory = bookFactory;
    }

    public void addBook(BookInterface book) {
        libraryService.addBook(book);
    }

    public void importExternalBook(String json, BookType type) {
        BookInterface adaptedBook = externalBookJsonAdapter.adapt(json, type, bookFactory);
        libraryService.addBook(adaptedBook);
        System.out.println("Imported external JSON book as internal entity.");
    }

    public boolean requestBorrow(String title, User user, int requestedDays) {
        BookInterface book = libraryService.findBook(title);
        if (book == null) {
            System.out.println("Cannot process request. Book not found: " + title);
            return false;
        }

        if (!book.isAvailable()) {
            System.out.println(book.getTitle() + " is unavailable, so the system created a reservation for " + user.getName() + ".");
            libraryService.reserveBook(title, user);
            return false;
        }

        if (!book.isBorrowable()) {
            System.out.println(book.getTitle() + " cannot be borrowed.");
            return false;
        }

        if (requestedDays > book.getBorrowDurationDays()) {
            System.out.println(
                    "Request rejected. " + book.getTitle() + " allows up to " + book.getBorrowDurationDays() + " days, but " +
                            requestedDays + " were requested."
            );
            return false;
        }

        BorrowRequest request = new BorrowRequest(user, book, requestedDays);
        boolean approved = approvalChain.handle(request);

        if (!approved) {
            System.out.println("Borrow request was not approved.");
            return false;
        }

        return libraryService.borrowBook(title, user);
    }

    public void returnBook(String title) {
        libraryService.returnBook(title);
    }
}
