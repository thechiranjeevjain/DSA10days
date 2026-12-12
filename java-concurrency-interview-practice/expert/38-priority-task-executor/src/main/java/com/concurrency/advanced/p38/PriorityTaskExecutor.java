package com.concurrency.advanced.p38;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
/**
 * Problem 38 – Priority Task Executor
 * Backed by PriorityBlockingQueue; higher int priority runs first; equal priority → FIFO by seq.
 *
 * TODO constructor:   new ThreadPoolExecutor(threads,threads,0,MILLISECONDS,new PriorityBlockingQueue<>())
 * TODO execute(t,p):  executor.execute(new PriorityTask<>(t,p,SEQ.getAndIncrement(),completedCount))
 * TODO submit(c,p):   wrap in FutureTask, create PriorityTask, execute, return future
 * TODO PriorityTask.run():        future.run(); completedCount.incrementAndGet()
 * TODO PriorityTask.compareTo():  Integer.compare(other.priority,this.priority) then Long.compare(seq)
 */
public class PriorityTaskExecutor {
    private static final AtomicLong SEQ = new AtomicLong(0);
    private final AtomicLong completedCount = new AtomicLong(0);
    private final ThreadPoolExecutor executor;
    public PriorityTaskExecutor(int threads) {
        executor = new ThreadPoolExecutor(threads,threads,0,TimeUnit.MILLISECONDS,new PriorityBlockingQueue<>());
    }
    public void execute(Runnable task, int priority) { executor.execute(new PriorityTask<>(task,priority,SEQ.getAndIncrement(),completedCount)); }
    public <T> Future<T> submit(Callable<T> task, int priority) {
        PriorityTask<T> wrapped=new PriorityTask<>(task,priority,SEQ.getAndIncrement(),completedCount);
        executor.execute(wrapped); return wrapped.getFuture();
    }
    public void shutdown()                                     { executor.shutdown(); }
    public boolean awaitTermination(long ms) throws InterruptedException { return executor.awaitTermination(ms,TimeUnit.MILLISECONDS); }
    public long getCompletedCount() { return completedCount.get(); }
    public long getQueueSize()      { return executor.getQueue().size(); }

    static class PriorityTask<T> implements Runnable, Comparable<PriorityTask<?>> {
        private final FutureTask<T> future;
        private final int priority;
        private final long seq;
        private final AtomicLong completedCount;
        PriorityTask(Runnable r, int p, long s, AtomicLong c) { future=new FutureTask<>(r,null);priority=p;seq=s;completedCount=c; }
        PriorityTask(Callable<T> c, int p, long s, AtomicLong cnt) { future=new FutureTask<>(c);priority=p;seq=s;completedCount=cnt; }
        @Override public void run() { try{future.run();}finally{completedCount.incrementAndGet();} }
        FutureTask<T> getFuture() { return future; }
        @Override public int compareTo(PriorityTask<?> o) { int byPriority=Integer.compare(o.priority,priority);return byPriority!=0?byPriority:Long.compare(seq,o.seq); }
    }
}
