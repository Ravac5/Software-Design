import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class ejercicio2_8main {
    public static void main(String[] args) {
        supplySector warehouse = new supplySector("Deposito");
        supplySector consultations = new supplySector("Consultorios");
        supplySector laboratory = new supplySector("Laboratorio");

        System.out.println("Same registry in all sectors: "
                + (warehouse.getRegistry() == consultations.getRegistry()
                && consultations.getRegistry() == laboratory.getRegistry()));
        System.out.println("Same registry as getInstance(): "
                + (warehouse.getRegistry() == supplyRegistry.getInstance()));

        supplyRegistry registry = supplyRegistry.getInstance();
        LocalDate date = LocalDate.of(2026, 11, 29);

        System.out.println();
        System.out.println("================ INITIAL ENTRIES ================");
        System.out.println(warehouse.registerEntry("INSUMO-001", 100, date));
        System.out.println(warehouse.registerEntry("INSUMO-002", 50, date));
        System.out.println(laboratory.registerEntry("INSUMO-003", 20, date));

        System.out.println();
        System.out.println("================ EXITS ================");
        System.out.println(consultations.registerExit("INSUMO-001", 30, date));
        System.out.println(laboratory.registerExit("INSUMO-002", 10, date));
        System.out.println(warehouse.registerExit("INSUMO-001", 20, date));

        System.out.println();
        System.out.println("================ FULL HISTORY ================");
        printMovements(registry.getHistory());

        System.out.println();
        System.out.println("================ BALANCES ================");
        for (Map.Entry<String, Integer> entry : registry.getBalances().entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println();
        System.out.println("================ FILTER BY SUPPLY: INSUMO-001 ================");
        printMovements(registry.getBySupply("INSUMO-001"));

        System.out.println();
        System.out.println("================ FILTER BY SECTOR: Consultorios ================");
        printMovements(registry.getBySector("Consultorios"));

        System.out.println();
        System.out.println("================ FILTER BY SUPPLY + SECTOR ================");
        printMovements(registry.getBySupplyAndSector("INSUMO-001", "Deposito"));

        System.out.println();
        System.out.println("================ VALIDATION TESTS ================");
        try {
            consultations.registerExit("INSUMO-999", 5, date);
        } catch (IllegalStateException e) {
            System.out.println("Exit without initial entry rejected: " + e.getMessage());
        }
        try {
            consultations.registerExit("INSUMO-002", 100, date);
        } catch (IllegalStateException e) {
            System.out.println("Exit exceeding balance rejected: " + e.getMessage());
        }
        try {
            warehouse.registerEntry("INSUMO-004", 0, date);
        } catch (IllegalArgumentException e) {
            System.out.println("Zero quantity rejected: " + e.getMessage());
        }
        try {
            warehouse.registerEntry("INSUMO-004", -5, date);
        } catch (IllegalArgumentException e) {
            System.out.println("Negative quantity rejected: " + e.getMessage());
        }
        try {
            warehouse.registerEntry("", 10, date);
        } catch (IllegalArgumentException e) {
            System.out.println("Empty supply code rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("================ IMMUTABLE HISTORY ================");
        try {
            registry.getHistory().clear();
            System.out.println("History was modified (unexpected)");
        } catch (UnsupportedOperationException e) {
            System.out.println("History cannot be modified from client code");
        }

        System.out.println();
        System.out.println("================ FINAL STATE ================");
        System.out.println("Total movements: " + registry.getTotalMovements());
        System.out.println("INSUMO-001 balance: " + registry.getBalance("INSUMO-001"));
        System.out.println("INSUMO-002 balance: " + registry.getBalance("INSUMO-002"));
        System.out.println("INSUMO-003 balance: " + registry.getBalance("INSUMO-003"));
        System.out.println("=============================================");
    }

    private static void printMovements(List<movement> movements) {
        if (movements.isEmpty()) {
            System.out.println("(no movements)");
            return;
        }
        for (movement movement : movements) {
            System.out.println(movement);
        }
    }
}
