import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ejercicio2_7main {
    public static void main(String[] args) {
        terminal terminal1 = new terminal("T1");
        terminal terminal2 = new terminal("T2");
        terminal terminal3 = new terminal("T3");

        System.out.println("Same generator in all terminals: "
                + (terminal1.getGenerator() == terminal2.getGenerator()
                && terminal2.getGenerator() == terminal3.getGenerator()));
        System.out.println("Same generator as getInstance(): "
                + (terminal1.getGenerator() == ticketGenerator.getInstance()));

        ticketGenerator generator = ticketGenerator.getInstance();
        System.out.println("Last number before requests: " + generator.getLastNumber());

        terminal[] terminals = {terminal1, terminal2, terminal3};
        int requests = 21;
        for (int i = 0; i < requests; i++) {
            terminal current = terminals[i % terminals.length];
            ticket ticket = current.requestNumber();
            System.out.println("Request " + (i + 1) + " -> " + ticket);
        }

        System.out.println();
        System.out.println("Last number after " + requests + " requests: " + generator.getLastNumber());

        System.out.println();
        System.out.println("================ LAST NUMBER WITHOUT INCREMENT ================");
        int before = generator.getLastNumber();
        int firstRead = generator.getLastNumber();
        int secondRead = generator.getLastNumber();
        int after = generator.getLastNumber();
        System.out.println("Before: " + before);
        System.out.println("Read 1: " + firstRead);
        System.out.println("Read 2: " + secondRead);
        System.out.println("After: " + after);
        System.out.println("Counter unchanged: " + (before == after));

        System.out.println();
        System.out.println("Next request after reads: " + terminal2.requestNumber());

        System.out.println();
        System.out.println("================ HISTORY ================");
        List<ticket> history = new ArrayList<>(generator.getHistory());
        for (ticket ticket : history) {
            System.out.println(ticket);
        }

        System.out.println();
        System.out.println("================ VALIDATION ================");
        Set<Integer> uniqueNumbers = new HashSet<>();
        int duplicates = 0;
        boolean consecutive = true;
        for (int i = 0; i < history.size(); i++) {
            ticket ticket = history.get(i);
            if (!uniqueNumbers.add(ticket.getNumber())) {
                duplicates++;
            }
            if (ticket.getNumber() != i + 1) {
                consecutive = false;
            }
        }
        System.out.println("Total issued: " + history.size());
        System.out.println("Unique numbers: " + uniqueNumbers.size());
        System.out.println("Duplicates: " + duplicates);
        System.out.println("Consecutive starting at 1: " + consecutive);
        System.out.println("Last number after reads and next request: " + generator.getLastNumber());
        System.out.println("===========================================");
    }
}
