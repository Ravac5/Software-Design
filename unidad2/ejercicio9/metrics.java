import java.util.ArrayDeque;
import java.util.concurrent.atomic.LongAdder;

public class metrics {
    private static final int MAX_SAMPLES = 20;
    private long totalSamples;
    private Double lifetimeSum, lifetimeMin, lifetimeMax;
    private ArrayDeque<Double> networkLatency;
    private final Object latencyLock = new Object();

    private LongAdder operations = new LongAdder();

    public metrics(){
        networkLatency = new ArrayDeque<>(MAX_SAMPLES);
        totalSamples = 0;
        lifetimeSum = 0.0;
        lifetimeMin = Double.POSITIVE_INFINITY;
        lifetimeMax = Double.NEGATIVE_INFINITY;
    }

    public void recordLatency(Double ms){
        if (ms == null){
            throw new IllegalArgumentException("null not accepted!");
        }
        synchronized(latencyLock){
            if (networkLatency.size() >= MAX_SAMPLES) {
                networkLatency.removeFirst();
            }
            networkLatency.add(ms);
            totalSamples++;
            lifetimeSum += ms;
            if (ms > lifetimeMax){
                lifetimeMax = ms;
            }
            if (ms < lifetimeMin){
                lifetimeMin = ms;
            }
        }
    }
    public metricSnapshot export(){
        synchronized(latencyLock){
            return new metricSnapshot(
                getOperations(),
                getMaxLatency(),
                getMinLatency(),
                getAvgLatency(),
                getRecentMax(),
                getRecentMin(),
                getRecentAvg()
            );
        }
    }

    public void incrementOperation(){
        operations.increment();
    }

    private Double getAvgLatency(){
        if (totalSamples != 0){
            return lifetimeSum / totalSamples;
        } else {
           return 0.0;
        }
    }

    private Double getMinLatency(){
        return totalSamples == 0 ? 0.0 : lifetimeMin;
    }

    private Double getMaxLatency(){
        return totalSamples == 0 ? 0.0 : lifetimeMax;
    }

    private long getOperations(){
        return operations.sum();
    }

    private Double getRecentMax(){
        if (networkLatency.isEmpty()){
            return 0.0;
        }
        Double max = Double.NEGATIVE_INFINITY;
        for (Double v : networkLatency){
            if (v > max){
                max = v;
            }
        }
        return max;
    }

    private Double getRecentMin(){
        if (networkLatency.isEmpty()){
            return 0.0;
        }
        Double min = Double.POSITIVE_INFINITY;
        for (Double v: networkLatency){
            if (min > v){
                min = v;
            }
        }
        return min;
    }

    private Double getRecentAvg(){
        if (networkLatency.isEmpty()){
            return 0.0;
        }
        Double sum = 0.0;
        for (Double v : networkLatency){
            sum += v;
        }
        return sum / networkLatency.size();
    }
}
