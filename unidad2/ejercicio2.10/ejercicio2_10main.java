import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ejercicio2_10main {
    private static final int THREADS = 20;

    public static void main(String[] args) throws Exception {
        receptionDesk reception = new receptionDesk();
        selfServiceKiosk kiosk = new selfServiceKiosk();

        System.out.println("Same manager in both components: " + (reception.getManager() == kiosk.getManager()));
        System.out.println("Same manager as getInstance(): "
                + (reception.getManager() == appointmentManager.getInstance()));

        appointmentManager manager = appointmentManager.getInstance();
        String professional = "Dr. Perez";
        LocalDate date = LocalDate.of(2026, 11, 30);

        manager.loadSlot(professional, date, LocalTime.of(9, 0));
        manager.loadSlot(professional, date, LocalTime.of(9, 30));
        manager.loadSlot(professional, date, LocalTime.of(10, 0));
        manager.loadSlot(professional, date, LocalTime.of(10, 30));
        manager.loadSlot(professional, date, LocalTime.of(11, 0));
        manager.loadSlot("Dra. Gomez", date, LocalTime.of(9, 0));

        System.out.println();
        System.out.println("================ INITIAL AGENDA (RECEPTION) ================");
        reception.showAgenda(professional, date);
        System.out.println();
        System.out.println("================ INITIAL AGENDA (KIOSK) ================");
        kiosk.showAgenda(professional, date);
        System.out.println();
        System.out.println("Dra. Gomez agenda size: " + manager.getAgenda("Dra. Gomez", date).size());
        System.out.println("Available slots for Dr. Perez: " + manager.getAvailableSlots(professional, date).size());

        System.out.println();
        System.out.println("================ 20 THREADS RESERVE THE SAME SLOT ================");
        LocalTime targetTime = LocalTime.of(9, 0);
        Set<appointmentManager> instances = ConcurrentHashMap.newKeySet();
        Set<String> winners = ConcurrentHashMap.newKeySet();
        AtomicInteger reserved = new AtomicInteger();
        AtomicInteger occupied = new AtomicInteger();
        AtomicInteger notAvailable = new AtomicInteger();

        ExecutorService pool = Executors.newFixedThreadPool(THREADS);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(THREADS);

        for (int i = 1; i <= THREADS; i++) {
            final String patient = String.format("PAC-%03d", i);
            pool.submit(() -> {
                try {
                    start.await();
                    appointmentManager current = appointmentManager.getInstance();
                    instances.add(current);
                    appointmentResult result = current.reserve(patient, professional, date, targetTime);
                    switch (result) {
                        case RESERVED:
                            reserved.incrementAndGet();
                            winners.add(patient);
                            break;
                        case OCCUPIED:
                            occupied.incrementAndGet();
                            break;
                        case NOT_AVAILABLE:
                            notAvailable.incrementAndGet();
                            break;
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    done.countDown();
                }
            });
        }

        start.countDown();
        done.await();
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Distinct manager instances: " + instances.size());
        System.out.println("Reserved: " + reserved.get());
        System.out.println("Rejected as occupied: " + occupied.get());
        System.out.println("Rejected as not available: " + notAvailable.get());
        System.out.println("Winner: " + winners);

        System.out.println();
        System.out.println("================ AGENDA AFTER CONCURRENT RESERVATION ================");
        reception.showAgenda(professional, date);

        System.out.println();
        System.out.println("================ MORE RESERVATIONS ================");
        System.out.println("Reception reserves 09:30 for PAC-101: "
                + reception.reserve("PAC-101", professional, date, LocalTime.of(9, 30)));
        System.out.println("Kiosk reserves 10:00 for PAC-102: "
                + kiosk.reserve("PAC-102", professional, date, LocalTime.of(10, 0)));
        reception.showAgenda(professional, date);

        System.out.println();
        System.out.println("================ CANCEL EXISTING APPOINTMENT ================");
        appointment cancelled = kiosk.cancel(professional, date, LocalTime.of(9, 30));
        System.out.println("Cancelled: " + cancelled);
        System.out.println("Reception reserves 09:30 for PAC-103: "
                + reception.reserve("PAC-103", professional, date, LocalTime.of(9, 30)));
        kiosk.showAgenda(professional, date);

        System.out.println();
        System.out.println("================ CANCEL NONEXISTENT APPOINTMENT ================");
        List<agendaEntry> before = reception.getAgenda(professional, date);
        appointment nonexistent = reception.cancel(professional, date, LocalTime.of(10, 30));
        List<agendaEntry> after = reception.getAgenda(professional, date);
        System.out.println("Cancelled nonexistent: " + nonexistent);
        System.out.println("Agenda size before: " + before.size() + ", after: " + after.size());
        System.out.println("Agenda unchanged: " + agendasEqual(before, after));

        System.out.println();
        System.out.println("================ VALIDATION TESTS ================");
        System.out.println("Reserve unloaded slot: "
                + manager.reserve("PAC-201", professional, date, LocalTime.of(15, 0)));
        System.out.println("Reserve occupied slot: "
                + manager.reserve("PAC-202", professional, date, LocalTime.of(9, 0)));
        try {
            manager.reserve("", professional, date, LocalTime.of(11, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Empty patient rejected: " + e.getMessage());
        }
        try {
            manager.reserve("PAC-203", "", date, LocalTime.of(11, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Empty professional rejected: " + e.getMessage());
        }
        try {
            manager.reserve("PAC-203", professional, null, LocalTime.of(11, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Null date rejected: " + e.getMessage());
        }
        try {
            manager.reserve("PAC-203", professional, date, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Null time rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("================ FINAL AGENDA ================");
        reception.showAgenda(professional, date);
        System.out.println("Available slots for Dr. Perez: " + manager.getAvailableSlots(professional, date).size());
        System.out.println("=============================================");
    }

    private static boolean agendasEqual(List<agendaEntry> first, List<agendaEntry> second) {
        if (first.size() != second.size()) {
            return false;
        }
        for (int i = 0; i < first.size(); i++) {
            agendaEntry left = first.get(i);
            agendaEntry right = second.get(i);
            if (!left.getSlot().equals(right.getSlot())) {
                return false;
            }
            if (left.getPatient() == null ? right.getPatient() != null
                    : !left.getPatient().equals(right.getPatient())) {
                return false;
            }
        }
        return true;
    }
}
