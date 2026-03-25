public class EBook extends Book {
    public EBook(String title, String author, int year, boolean borrowable) {
        super(title, author, year, borrowable);
    }

    @Override
    public String getDescription() {
        return "E-Book: " + super.getDescription();
    }
}
