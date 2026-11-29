import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

public final class printManager {
    private static final class Holder {
        private static final printManager INSTANCE = new printManager();
    }

    private final Queue<printJob> queue = new ArrayDeque<>();
    private final List<printJob> processed = new ArrayList<>();
    private final Set<String> knownIds = new HashSet<>();
    private final ReentrantLock lock = new ReentrantLock();

    private printManager() {
    }

    public static printManager getInstance() {
        return Holder.INSTANCE;
    }

    public boolean enqueue(printJob job) {
        if (job == null) {
            throw new IllegalArgumentException("job must not be null");
        }

        lock.lock();
        try {
            if (!knownIds.add(job.getId())) {
                return false;
            }
            queue.add(job);
            return true;
        } finally {
            lock.unlock();
        }
    }

    public boolean enqueue(String id, String name, String sector, int pages) {
        return enqueue(new printJob(id, name, sector, pages));
    }

    public printJob processNext() {
        printJob job;
        lock.lock();
        try {
            job = queue.poll();
            if (job != null) {
                processed.add(job);
            }
        } finally {
            lock.unlock();
        }

        if (job != null) {
            System.out.println("[PRINT] " + job);
        }
        return job;
    }

    public int processAll() {
        int count = 0;
        while (processNext() != null) {
            count++;
        }
        return count;
    }

    public int getPendingCount() {
        lock.lock();
        try {
            return queue.size();
        } finally {
            lock.unlock();
        }
    }

    public int getProcessedCount() {
        lock.lock();
        try {
            return processed.size();
        } finally {
            lock.unlock();
        }
    }

    public List<printJob> getProcessedJobs() {
        lock.lock();
        try {
            return Collections.unmodifiableList(new ArrayList<>(processed));
        } finally {
            lock.unlock();
        }
    }

    public void printReport() {
        List<printJob> snapshot;
        lock.lock();
        try {
            snapshot = new ArrayList<>(processed);
        } finally {
            lock.unlock();
        }

        int totalPages = 0;
        Map<String, Integer> jobsBySector = new LinkedHashMap<>();
        for (printJob job : snapshot) {
            totalPages += job.getPages();
            jobsBySector.put(job.getSector(),
                    jobsBySector.getOrDefault(job.getSector(), 0) + 1);
        }

        System.out.println("================ PRINT REPORT ================");
        for (printJob job : snapshot) {
            System.out.println(job);
        }
        System.out.println("----------------------------------------------");
        System.out.println("Total processed: " + snapshot.size());
        System.out.println("Total pages: " + totalPages);
        System.out.println("Jobs by sector: " + jobsBySector);
        System.out.println("==============================================");
    }
}
