import java.util.List;

public class queryScreen {
    private final bookCatalog catalog;

    public queryScreen() {
        catalog = bookCatalog.getInstance();
    }

    public bookCatalog getCatalog() {
        return catalog;
    }

    public void showCatalog() {
        List<book> books = catalog.getAllBooks();
        System.out.println("================ CATALOG ================");
        if (books.isEmpty()) {
            System.out.println("(empty catalog)");
            return;
        }
        for (book book : books) {
            System.out.println(book);
        }
        System.out.println("Total books: " + books.size());
    }

    public void showSearchResults(String text) {
        List<book> results = catalog.search(text);
        System.out.println("Search: " + text);
        if (results.isEmpty()) {
            System.out.println("(no results)");
            return;
        }
        for (book book : results) {
            System.out.println(book);
        }
    }
}
