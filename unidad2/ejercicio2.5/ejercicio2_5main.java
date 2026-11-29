import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ejercicio2_5main {
    private static final int REQUESTS = 30;

    public static void main(String[] args) throws Exception {
        Set<reservationManager> instances = ConcurrentHashMap.newKeySet();
        AtomicInteger reserved = new AtomicInteger();
        AtomicInteger full = new AtomicInteger();
        AtomicInteger duplicate = new AtomicInteger();

        ExecutorService pool = Executors.newFixedThreadPool(REQUESTS);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(REQUESTS);

        for (int i = 1; i <= REQUESTS; i++) {
            final String memberId = String.format("SOC-%03d", i);
            pool.submit(() -> {
                try {
                    start.await();
                    reservationManager manager = reservationManager.getInstance();
                    instances.add(manager);
                    reservationResult result = manager.reserve(memberId);
                    switch (result) {
                        case RESERVED:
                            reserved.incrementAndGet();
                            break;
                        case FULL:
                            full.incrementAndGet();
                            break;
                        case DUPLICATE:
                            duplicate.incrementAndGet();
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

        reservationManager manager = reservationManager.getInstance();

        System.out.println("Distinct singleton instances created: " + instances.size());
        System.out.println("Concurrent requests: " + REQUESTS);
        System.out.println("Reserved: " + reserved.get());
        System.out.println("Rejected because full: " + full.get());
        System.out.println("Rejected because duplicate: " + duplicate.get());

        System.out.println();
        System.out.println("================ ACTIVE RESERVATIONS ================");
        List<String> active = new ArrayList<>(manager.getActiveReservations());
        Collections.sort(active);
        for (String member : active) {
            System.out.println(member);
        }
        System.out.println("Active reservations: " + active.size());
        System.out.println("Available seats: " + manager.getAvailableSeats());

        System.out.println();
        System.out.println("================ INVARIANTS ================");
        System.out.println("Active <= " + reservationManager.TOTAL_SEATS + ": "
                + (active.size() <= reservationManager.TOTAL_SEATS));
        System.out.println("Available >= 0: " + (manager.getAvailableSeats() >= 0));
        System.out.println("Active + available == " + reservationManager.TOTAL_SEATS + ": "
                + (active.size() + manager.getAvailableSeats() == reservationManager.TOTAL_SEATS));

        System.out.println();
        System.out.println("================ DUPLICATE RESERVATION ================");
        String existingMember = active.get(0);
        reservationResult duplicateResult = manager.reserve(existingMember);
        System.out.println("Reserve " + existingMember + " again: " + duplicateResult);
        System.out.println("Available seats: " + manager.getAvailableSeats());

        System.out.println();
        System.out.println("================ CANCEL EXISTING RESERVATION ================");
        boolean cancelled = manager.cancel(existingMember);
        System.out.println("Cancel " + existingMember + ": " + cancelled);
        System.out.println("Available seats: " + manager.getAvailableSeats());

        System.out.println();
        System.out.println("================ CANCEL NONEXISTENT RESERVATION ================");
        int before = manager.getAvailableSeats();
        boolean cancelledAgain = manager.cancel("SOC-999");
        int after = manager.getAvailableSeats();
        System.out.println("Cancel SOC-999: " + cancelledAgain);
        System.out.println("Available before: " + before + ", after: " + after);

        System.out.println();
        System.out.println("================ NEW RESERVATION AFTER CANCEL ================");
        reservationResult newResult = manager.reserve("SOC-999");
        System.out.println("Reserve SOC-999: " + newResult);
        System.out.println("Available seats: " + manager.getAvailableSeats());
        System.out.println("Final active reservations: " + manager.getActiveReservations().size());
        System.out.println("=====================================================");
    }
}
