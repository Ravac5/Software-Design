import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class bookCatalog {
    private static volatile bookCatalog instance;

    private final Map<String, book> books = new LinkedHashMap<>();
    private final Object lock = new Object();

    private bookCatalog() {
    }

    public static bookCatalog getInstance() {
        if (instance != null) {
            return instance;
        }
        synchronized (bookCatalog.class) {
            if (instance == null) {
                instance = new bookCatalog();
            }
            return instance;
        }
    }

    public void addBook(book book) {
        if (book == null) {
            throw new IllegalArgumentException("book must not be null");
        }
        synchronized (lock) {
            if (books.containsKey(book.getCode())) {
                throw new IllegalArgumentException("duplicate book code: " + book.getCode());
            }
            books.put(book.getCode(), book);
        }
    }

    public void addBook(String code, String title, String author, int copies) {
        addBook(new book(code, title, author, copies));
    }

    public List<book> search(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("search text must not be empty");
        }
        String query = text.trim().toLowerCase(Locale.ROOT);

        List<book> results = new ArrayList<>();
        synchronized (lock) {
            for (book book : books.values()) {
                if (book.getTitle().toLowerCase(Locale.ROOT).contains(query)
                        || book.getAuthor().toLowerCase(Locale.ROOT).contains(query)) {
                    results.add(book);
                }
            }
        }
        return Collections.unmodifiableList(results);
    }

    public book updateCopies(String code, int copies) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code must not be empty");
        }
        if (copies < 0) {
            throw new IllegalArgumentException("copies must not be negative");
        }

        synchronized (lock) {
            book current = books.get(code.trim());
            if (current == null) {
                throw new IllegalArgumentException("book not found: " + code);
            }
            book updated = current.withCopies(copies);
            books.put(updated.getCode(), updated);
            return updated;
        }
    }

    public List<book> getAllBooks() {
        synchronized (lock) {
            return Collections.unmodifiableList(new ArrayList<>(books.values()));
        }
    }

    public int getTotalBooks() {
        synchronized (lock) {
            return books.size();
        }
    }
}
