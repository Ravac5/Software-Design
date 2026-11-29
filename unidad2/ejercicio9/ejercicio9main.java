public class ejercicio9main {
    public static void main(String[] args){
        systemMonitor monitor = systemMonitor.getInstance();

        monitor.recordLatency(500.0);          // un pico viejo
        monitor.incrementOperation();
        for (int i = 0; i < 25; i++){
            monitor.recordLatency(10.0 + i);   // 10.0 a 34.0
            monitor.incrementOperation();
        }

        monitor.export().printSummary();
    }
}
