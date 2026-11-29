public final class book {
    private final String code;
    private final String title;
    private final String author;
    private final int copies;

    public book(String code, String title, String author, int copies) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code must not be empty");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("title must not be empty");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("author must not be empty");
        }
        if (copies < 0) {
            throw new IllegalArgumentException("copies must not be negative");
        }
        this.code = code.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.copies = copies;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getCopies() {
        return copies;
    }

    public book withCopies(int copies) {
        return new book(code, title, author, copies);
    }

    @Override
    public String toString() {
        return code + " | " + title + " | " + author + " | copies: " + copies;
    }
}
