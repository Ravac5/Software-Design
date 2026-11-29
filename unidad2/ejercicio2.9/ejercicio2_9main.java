import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ejercicio2_9main {
    private static final int THREADS = 10;
    private static final int DOCS_PER_THREAD = 3;
    private static final String[] SECTORS = {"Recepcion", "Facturacion", "Archivo"};

    public static void main(String[] args) throws Exception {
        Set<printManager> instances = ConcurrentHashMap.newKeySet();
        ExecutorService pool = Executors.newFixedThreadPool(THREADS);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(THREADS);

        for (int t = 0; t < THREADS; t++) {
            final int threadIndex = t;
            pool.submit(() -> {
                try {
                    start.await();
                    printManager manager = printManager.getInstance();
                    instances.add(manager);
                    for (int j = 0; j < DOCS_PER_THREAD; j++) {
                        int docNumber = threadIndex * DOCS_PER_THREAD + j + 1;
                        String id = String.format("DOC-%03d", docNumber);
                        String name = "Documento " + docNumber;
                        String sector = SECTORS[threadIndex % SECTORS.length];
                        int pages = 1 + (docNumber % 5);
                        manager.enqueue(id, name, sector, pages);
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

        printManager manager = printManager.getInstance();
        System.out.println("Distinct print manager instances: " + instances.size());
        System.out.println("Documents enqueued: " + manager.getPendingCount());
        System.out.println("Documents processed: " + manager.getProcessedCount());

        System.out.println();
        System.out.println("================ DUPLICATE DOCUMENT ================");
        boolean duplicateAccepted = manager.enqueue("DOC-001", "Documento duplicado", "Recepcion", 2);
        System.out.println("Duplicate accepted: " + duplicateAccepted);
        System.out.println("Pending after duplicate attempt: " + manager.getPendingCount());

        System.out.println();
        System.out.println("================ PROCESSING QUEUE ================");
        int processedNow = manager.processAll();
        System.out.println("Processed in this run: " + processedNow);

        System.out.println();
        System.out.println("================ PROCESSED JOBS CHECK ================");
        List<printJob> processed = manager.getProcessedJobs();
        Set<String> processedIds = new HashSet<>();
        int duplicates = 0;
        for (printJob job : processed) {
            if (!processedIds.add(job.getId())) {
                duplicates++;
            }
        }
        System.out.println("Processed jobs: " + processed.size());
        System.out.println("Unique processed ids: " + processedIds.size());
        System.out.println("Duplicates processed: " + duplicates);
        System.out.println("Pending after processing: " + manager.getPendingCount());

        System.out.println();
        manager.printReport();

        System.out.println();
        System.out.println("================ VALIDATION TESTS ================");
        try {
            manager.enqueue("", "Documento invalido", "Recepcion", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Empty id rejected: " + e.getMessage());
        }
        try {
            manager.enqueue("DOC-999", " ", "Recepcion", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Empty name rejected: " + e.getMessage());
        }
        try {
            manager.enqueue("DOC-999", "Documento invalido", "Recepcion", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Zero pages rejected: " + e.getMessage());
        }
        try {
            manager.enqueue("DOC-999", "Documento invalido", "Recepcion", -3);
        } catch (IllegalArgumentException e) {
            System.out.println("Negative pages rejected: " + e.getMessage());
        }
    }
}
