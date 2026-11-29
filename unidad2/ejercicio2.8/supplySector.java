import java.time.LocalDate;

public class supplySector {
    private final String name;
    private final supplyRegistry registry;

    public supplySector(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("sector name must not be empty");
        }
        this.name = name.trim();
        this.registry = supplyRegistry.getInstance();
    }

    public String getName() {
        return name;
    }

    public supplyRegistry getRegistry() {
        return registry;
    }

    public movement registerEntry(String supplyCode, int quantity, LocalDate date) {
        return registry.registerMovement(supplyCode, movementType.IN, quantity, name, date);
    }

    public movement registerExit(String supplyCode, int quantity, LocalDate date) {
        return registry.registerMovement(supplyCode, movementType.OUT, quantity, name, date);
    }
}
