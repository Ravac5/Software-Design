public final class printJob {
    private final String id;
    private final String name;
    private final String sector;
    private final int pages;

    public printJob(String id, String name, String sector, int pages) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("document id must not be empty");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("document name must not be empty");
        }
        if (sector == null || sector.trim().isEmpty()) {
            throw new IllegalArgumentException("sector must not be empty");
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("pages must be greater than zero");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.sector = sector.trim();
        this.pages = pages;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSector() {
        return sector;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | sector: " + sector + " | pages: " + pages;
    }
}
