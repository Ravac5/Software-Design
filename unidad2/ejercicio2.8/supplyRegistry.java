import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class supplyRegistry {
    private static final class Holder {
        private static final supplyRegistry INSTANCE = new supplyRegistry();
    }

    private final List<movement> movements = new ArrayList<>();
    private final Object lock = new Object();

    private supplyRegistry() {
    }

    public static supplyRegistry getInstance() {
        return Holder.INSTANCE;
    }

    public movement registerMovement(String supplyCode, movementType type, int quantity,
                                     String sector, LocalDate date) {
        String normalizedSupply = validateText(supplyCode, "supply code");
        String normalizedSector = validateText(sector, "sector");
        if (type == null) {
            throw new IllegalArgumentException("movement type must not be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be greater than zero");
        }
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }

        synchronized (lock) {
            if (type == movementType.OUT) {
                if (!hasMovementsFor(normalizedSupply)) {
                    throw new IllegalStateException("supply has no initial entry: " + normalizedSupply);
                }
                int currentBalance = calculateBalance(normalizedSupply);
                if (quantity > currentBalance) {
                    throw new IllegalStateException("insufficient balance for " + normalizedSupply
                            + ": available " + currentBalance + ", requested " + quantity);
                }
            }

            movement movement = new movement(normalizedSupply, type, quantity, normalizedSector, date);
            movements.add(movement);
            return movement;
        }
    }

    public List<movement> getHistory() {
        synchronized (lock) {
            return Collections.unmodifiableList(new ArrayList<>(movements));
        }
    }

    public List<movement> getBySupply(String supplyCode) {
        String normalizedSupply = validateText(supplyCode, "supply code");
        return filter(normalizedSupply, null);
    }

    public List<movement> getBySector(String sector) {
        String normalizedSector = validateText(sector, "sector");
        return filter(null, normalizedSector);
    }

    public List<movement> getBySupplyAndSector(String supplyCode, String sector) {
        String normalizedSupply = validateText(supplyCode, "supply code");
        String normalizedSector = validateText(sector, "sector");
        return filter(normalizedSupply, normalizedSector);
    }

    public int getBalance(String supplyCode) {
        String normalizedSupply = validateText(supplyCode, "supply code");
        synchronized (lock) {
            return calculateBalance(normalizedSupply);
        }
    }

    public Map<String, Integer> getBalances() {
        synchronized (lock) {
            Map<String, Integer> balances = new LinkedHashMap<>();
            for (movement movement : movements) {
                int delta = movement.getType() == movementType.IN
                        ? movement.getQuantity()
                        : -movement.getQuantity();
                balances.put(movement.getSupplyCode(),
                        balances.getOrDefault(movement.getSupplyCode(), 0) + delta);
            }
            return Collections.unmodifiableMap(balances);
        }
    }

    public int getTotalMovements() {
        synchronized (lock) {
            return movements.size();
        }
    }

    private List<movement> filter(String supplyCode, String sector) {
        List<movement> result = new ArrayList<>();
        synchronized (lock) {
            for (movement movement : movements) {
                boolean matchesSupply = supplyCode == null || movement.getSupplyCode().equals(supplyCode);
                boolean matchesSector = sector == null || movement.getSector().equals(sector);
                if (matchesSupply && matchesSector) {
                    result.add(movement);
                }
            }
        }
        return Collections.unmodifiableList(result);
    }

    private boolean hasMovementsFor(String supplyCode) {
        for (movement movement : movements) {
            if (movement.getSupplyCode().equals(supplyCode)) {
                return true;
            }
        }
        return false;
    }

    private int calculateBalance(String supplyCode) {
        int balance = 0;
        for (movement movement : movements) {
            if (movement.getSupplyCode().equals(supplyCode)) {
                balance += movement.getType() == movementType.IN
                        ? movement.getQuantity()
                        : -movement.getQuantity();
            }
        }
        return balance;
    }

    private static String validateText(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " must not be empty");
        }
        return value.trim();
    }
}
