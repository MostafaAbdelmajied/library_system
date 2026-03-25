public class User implements AvailabilityObserver {
    private String name;
    private boolean premium;

    public User(String name, boolean premium) {
        this.name = name;
        this.premium = premium;
    }

    public String getName() {
        return name;
    }

    public boolean isPremium() {
        return premium;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    @Override
    public void onBookAvailable(BookInterface book) {
        System.out.println("Notification for " + name + ": " + book.getTitle() + " is now available.");
    }
}
