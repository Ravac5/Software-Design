public final class metricSnapshot {
    private long operations;
    private Double maxLatency, minLatency, avgLatency, recentMax, recentMin, recentAvg;
    public metricSnapshot(long operations, Double maxLatency, Double minLatency, Double avgLatency, Double recentMax, Double recentMin, Double recentAvg){
        this.operations = operations;
        this.maxLatency = maxLatency;
        this.minLatency = minLatency;
        this.avgLatency = avgLatency;
        this.recentMax = recentAvg;
        this.recentMin = recentMin;
        this.recentAvg = recentAvg;
    }

    public void printSummary(){
        System.out.println("============================TOTAL SUMMARY============================");
        System.out.println("Operations: " + operations);
        System.out.println("Max Latency: " + maxLatency);
        System.out.println("Min Latency: " + minLatency);
        System.out.println("Average Latency: " + avgLatency);
        System.out.println("============================LAST SUMMARY=============================");
        System.out.println("Last Max Latency: " + recentMax);
        System.out.println("Last Min Latency: " + recentMin);
        System.out.println("Last Average Latency: " + recentAvg);
        System.out.println("=====================================================================");
    }

    public long getOperations(){ return operations; }
    public Double getMaxLatency(){ return maxLatency; }
    public Double getMinLatency(){ return minLatency; }
    public Double getAvgLatency(){ return avgLatency; }
    public Double getRecentMaxLatency(){ return recentMax; }
    public Double getRecentMinLatency(){ return recentMin; }
    public Double getRecentAvgLatency(){ return recentAvg; }
}
