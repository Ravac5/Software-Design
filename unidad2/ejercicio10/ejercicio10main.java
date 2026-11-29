import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ejercicio10main {
    public static void main(String[] args) throws Exception {
        securityAudit monitor = securityAudit.getInstance();
        securityAudit sameMonitor = securityAudit.getInstance();
        System.out.println("Same singleton instance: " + (monitor == sameMonitor));

        String[] sessions = {"SES-1001", "SES-1002", "SES-1003", "SES-1004"};
        String[] actions = {"TRANSFERENCIA", "CAMBIO_PRIVILEGIOS", "CONSULTA_SALDO"};
        int eventsPerThread = 3;

        ExecutorService pool = Executors.newFixedThreadPool(sessions.length);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(sessions.length);

        for (int i = 0; i < sessions.length; i++) {
            final int index = i;
            pool.submit(() -> {
                try {
                    start.await();
                    for (int j = 0; j < eventsPerThread; j++) {
                        monitor.recordEvent(sessions[index], actions[(index + j) % actions.length]);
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

        System.out.println("Total records stored: " + monitor.getTotalRecords());
        monitor.printAuditTrail();

        System.out.println();
        System.out.println("================ INSTANCE PROTECTION ================");
        try {
            Constructor<securityAudit> constructor = securityAudit.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            System.out.println("Reflection attack: FAILED (a duplicate was created)");
        } catch (ReflectiveOperationException e) {
            Throwable cause = e.getCause() != null ? e.getCause() : e;
            System.out.println("Reflection attack blocked: " + cause.getMessage());
        }

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(buffer)) {
            out.writeObject(monitor);
        }
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(buffer.toByteArray()))) {
            securityAudit deserialized = (securityAudit) in.readObject();
            System.out.println("Same instance after deserialization: " + (deserialized == monitor));
        }

        try {
            monitor.clone();
            System.out.println("Clone attack: FAILED (a duplicate was created)");
        } catch (CloneNotSupportedException e) {
            System.out.println("Clone attack blocked: " + e.getMessage());
        }
        System.out.println("=====================================================");
    }
}
