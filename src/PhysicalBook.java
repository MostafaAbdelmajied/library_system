public class PhysicalBook extends Book {
    public PhysicalBook(String title, String author, int year, boolean borrowable) {
        super(title, author, year, borrowable);
    }

    @Override
    public String getDescription() {
        return "Physical Book: " + super.getDescription();
    }
}
