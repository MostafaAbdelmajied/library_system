public class HistoricalBook extends Book {
    public HistoricalBook(String title, String author, int year) {
        super(title, author, year, false);
    }

    @Override
    public String getDescription() {
        return "Historical Archive: " + super.getDescription();
    }
}
