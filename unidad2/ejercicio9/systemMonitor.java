public class systemMonitor {
    private final metrics metr = new metrics();

    private systemMonitor(){}

    private static final class Holder {
        private static final systemMonitor instance = new systemMonitor();
    }

    public static systemMonitor getInstance(){
        return Holder.instance;
    }

    public void recordLatency(Double ms){
        metr.recordLatency(ms);
    }

    public metricSnapshot export(){
        return metr.export();
    }

    public void incrementOperation(){
        metr.incrementOperation();
    }
}
