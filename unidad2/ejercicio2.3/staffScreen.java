public class staffScreen {
    private final bookCatalog catalog;

    public staffScreen() {
        catalog = bookCatalog.getInstance();
    }

    public bookCatalog getCatalog() {
        return catalog;
    }

    public void addBook(String code, String title, String author, int copies) {
        catalog.addBook(code, title, author, copies);
    }

    public book updateCopies(String code, int copies) {
        return catalog.updateCopies(code, copies);
    }
}
