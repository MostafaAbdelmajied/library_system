import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExternalBookJsonAdapter {
    public BookInterface adapt(String json, BookType type, BookFactory factory) {
        String title = extractString(json, "bookTitle");
        String author = extractString(json, "authorName");
        int year = extractInt(json, "year");
        boolean isBorrowable = extractBoolean(json, "isBorrowable");

        return factory.createBook(type, title, author, year, isBorrowable, false, false);
    }

    private String extractString(String json, String key) {
        Matcher matcher = Pattern.compile("\"" + key + "\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Missing string field: " + key);
        }
        return matcher.group(1);
    }

    private int extractInt(String json, String key) {
        Matcher matcher = Pattern.compile("\"" + key + "\"\\s*:\\s*(\\d+)").matcher(json);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Missing numeric field: " + key);
        }
        return Integer.parseInt(matcher.group(1));
    }

    private boolean extractBoolean(String json, String key) {
        Matcher matcher = Pattern.compile("\"" + key + "\"\\s*:\\s*(true|false)").matcher(json);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Missing boolean field: " + key);
        }
        return Boolean.parseBoolean(matcher.group(1));
    }
}
