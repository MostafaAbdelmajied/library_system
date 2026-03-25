public class Main {
    public static void main(String[] args) {
        LibraryService libraryService = LibraryService.getInstance();
        BookFactory bookFactory = new BookFactory();
        ExternalBookJsonAdapter jsonAdapter = new ExternalBookJsonAdapter();

        ApprovalHandler librarian = new LibrarianApprovalHandler();
        ApprovalHandler manager = new ManagerApprovalHandler();
        ApprovalHandler director = new DirectorApprovalHandler();
        librarian.setNext(manager).setNext(director);

        BorrowingFacade borrowingFacade = new BorrowingFacade(libraryService, librarian, jsonAdapter, bookFactory);

        BookInterface cleanCode = bookFactory.createBook(
                BookType.PHYSICAL, "Clean Code", "Robert C. Martin", 2008, true, false, false
        );
        BookInterface designPatternsPremium = bookFactory.createBook(
                BookType.PHYSICAL, "Design Patterns", "Erich Gamma", 1994, true, true, false
        );
        BookInterface premiumEbook = bookFactory.createBook(
                BookType.EBOOK, "Refactoring", "Martin Fowler", 1999, true, false, true
        );
        BookInterface historicalBook = bookFactory.createBook(
                BookType.HISTORICAL, "Ancient Manuscripts", "Library Archive", 1850, false, false, false
        );

        borrowingFacade.addBook(cleanCode);
        borrowingFacade.addBook(designPatternsPremium);
        borrowingFacade.addBook(premiumEbook);
        borrowingFacade.addBook(historicalBook);

        String externalBookJson = "{ \"bookTitle\": \"Domain-Driven Design\", \"isBorrowable\": true, " +
                "\"authorName\": \"Eric Evans\", \"year\": 2003 }";
        borrowingFacade.importExternalBook(externalBookJson, BookType.PHYSICAL);

        User premiumUser = new User("John", true);
        User regularUser = new User("Sara", false);

        borrowingFacade.requestBorrow("Clean Code", regularUser, 7);
        borrowingFacade.requestBorrow("Clean Code", premiumUser, 5);
        borrowingFacade.returnBook("Clean Code");

        borrowingFacade.requestBorrow("Design Patterns", premiumUser, 20);
        borrowingFacade.requestBorrow("Refactoring", regularUser, 10);
        borrowingFacade.requestBorrow("Refactoring", premiumUser, 10);
        borrowingFacade.requestBorrow("Ancient Manuscripts", premiumUser, 3);
        borrowingFacade.requestBorrow("Domain-Driven Design", premiumUser, 14);
    }
}
