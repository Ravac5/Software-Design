import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class movement {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final String supplyCode;
    private final movementType type;
    private final int quantity;
    private final String sector;
    private final LocalDate date;

    public movement(String supplyCode, movementType type, int quantity, String sector, LocalDate date) {
        if (supplyCode == null || supplyCode.trim().isEmpty()) {
            throw new IllegalArgumentException("supply code must not be empty");
        }
        if (type == null) {
            throw new IllegalArgumentException("movement type must not be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be greater than zero");
        }
        if (sector == null || sector.trim().isEmpty()) {
            throw new IllegalArgumentException("sector must not be empty");
        }
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
        this.supplyCode = supplyCode.trim();
        this.type = type;
        this.quantity = quantity;
        this.sector = sector.trim();
        this.date = date;
    }

    public String getSupplyCode() {
        return supplyCode;
    }

    public movementType getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSector() {
        return sector;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return supplyCode + " | " + type + " | qty: " + quantity
                + " | sector: " + sector + " | date: " + date.format(FORMAT);
    }
}
