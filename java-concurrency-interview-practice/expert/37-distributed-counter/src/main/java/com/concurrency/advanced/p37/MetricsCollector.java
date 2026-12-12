package com.concurrency.advanced.p37;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.LongAdder;
import java.util.stream.Collectors;
/**
 * Problem 37 – Distributed Counter: Metrics Collector
 * Per-endpoint request counts and latency totals using LongAdder.
 *
 * TODO recordRequest(endpoint):      computeIfAbsent(endpoint, k->new LongAdder()).increment()
 * TODO recordLatency(endpoint, ms):  latencyAdder.add(ms)
 * TODO getRequestCount(endpoint):    adder.sum() or 0
 * TODO getTotalLatency(endpoint):    adder.sum() or 0
 * TODO getAverageLatency(endpoint):  total/count or 0.0
 * TODO getTopEndpoints(n):           sort by count desc, limit n, return keys
 */
public class MetricsCollector {
    private final ConcurrentHashMap<String,LongAdder> requestCounts = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String,LongAdder> latencyTotals = new ConcurrentHashMap<>();
    public void recordRequest(String ep) { requestCounts.computeIfAbsent(ep, k -> new LongAdder()).increment(); }
    public void recordLatency(String ep, long ms) { latencyTotals.computeIfAbsent(ep, k -> new LongAdder()).add(ms); }
    public long getRequestCount(String ep) { LongAdder adder=requestCounts.get(ep); return adder==null?0:adder.sum(); }
    public long getTotalLatency(String ep) { LongAdder adder=latencyTotals.get(ep); return adder==null?0:adder.sum(); }
    public double getAverageLatency(String ep) { long count=getRequestCount(ep); return count==0?0.0:getTotalLatency(ep)/(double)count; }
    public List<String> getTopEndpoints(int n) {
        return requestCounts.entrySet().stream()
                .sorted(Comparator.<Map.Entry<String,LongAdder>>comparingLong(e -> e.getValue().sum()).reversed()
                        .thenComparing(Map.Entry::getKey))
                .limit(n).map(Map.Entry::getKey).collect(Collectors.toList());
    }
}
