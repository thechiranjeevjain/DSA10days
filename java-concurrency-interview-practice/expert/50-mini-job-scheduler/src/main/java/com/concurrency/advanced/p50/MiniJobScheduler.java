package com.concurrency.advanced.p50;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
/**
 * Problem 50 – Mini Job Scheduler (Capstone)
 * Integrates: priority queue, rate limiting, thread pool, metrics, futures, graceful shutdown.
 *
 * Architecture:
 *   - PriorityBlockingQueue<PendingJob> (higher priority = dequeued first)
 *   - Dispatcher thread: polls queue, acquires rate-limit token, submits to executor
 *   - Per-job-type metrics via ConcurrentHashMap<String,JobTypeMetrics> with LongAdder
 *   - JobHandle wraps CompletableFuture + AtomicReference<JobStatus>
 *
 * TODO submit(job):     if not RUNNING throw ISE; create JobHandle; enqueue PendingJob; return handle
 * TODO execute(pj):     markRunning; call work.call(); recordSuccess/Failure; markDone/Failed;
 *                       if recurring && RUNNING: re-enqueue with readyAt+=periodMs
 * TODO startDispatcher: daemon thread: poll queue 100ms; skip cancelled; skip if readyAt>now (requeue);
 *                       acquireToken(); executor.submit(()->executeJob(pj))
 * TODO acquireToken():  synchronized lazy-refill token bucket; sleep until token ready
 * TODO shutdown():      status=SHUTTING_DOWN; scheduler.shutdown; executor.shutdown; awaitTermination; status=TERMINATED
 * TODO shutdownNow():   status=SHUTTING_DOWN; cancel all queued; shutdownNow both; status=TERMINATED
 * TODO getMetrics():    snapshot all JobTypeMetrics
 */
public class MiniJobScheduler {
    public enum JobStatus       { PENDING, RUNNING, DONE, FAILED, CANCELLED }
    public enum SchedulerStatus { RUNNING, SHUTTING_DOWN, TERMINATED }

    public static class Job {
        public final String id, type; public final int priority; public final Callable<String> work;
        public final long delayMs, periodMs;
        public Job(String id,String type,int priority,Callable<String> work,long delay,long period){
            this.id=id;this.type=type;this.priority=priority;this.work=work;this.delayMs=delay;this.periodMs=period;
        }
        public static Job oneShot(String id,String type,int p,Callable<String> w){return new Job(id,type,p,w,0,0);}
        public static Job recurring(String id,String type,int p,Callable<String> w,long period){return new Job(id,type,p,w,0,period);}
    }

    public static class JobHandle {
        private final String jobId;
        private final CompletableFuture<String> future=new CompletableFuture<>();
        private final AtomicReference<JobStatus> status=new AtomicReference<>(JobStatus.PENDING);
        JobHandle(String id){this.jobId=id;}
        public String getJobId(){return jobId;}
        public JobStatus getStatus(){return status.get();}
        public Future<String> getFuture(){return future;}
        public boolean cancel(){
            if(status.compareAndSet(JobStatus.PENDING,JobStatus.CANCELLED)||status.compareAndSet(JobStatus.RUNNING,JobStatus.CANCELLED)){future.cancel(true);return true;}return false;
        }
        void markRunning(){status.compareAndSet(JobStatus.PENDING,JobStatus.RUNNING);}
        void markDone(String r){status.compareAndSet(JobStatus.RUNNING,JobStatus.DONE);future.complete(r);}
        void markFailed(Throwable t){status.compareAndSet(JobStatus.RUNNING,JobStatus.FAILED);future.completeExceptionally(t);}
        boolean isCancelled(){return status.get()==JobStatus.CANCELLED;}
    }

    public static class JobMetrics {
        public final long successCount,failureCount,totalExecutions; public final double averageLatencyMs;
        JobMetrics(long s,long f,long totalMs){successCount=s;failureCount=f;totalExecutions=s+f;averageLatencyMs=totalExecutions==0?0.0:(double)totalMs/totalExecutions;}
    }

    private static class JobTypeMetrics {
        final LongAdder success=new LongAdder(),failure=new LongAdder(),latencyMs=new LongAdder();
        void recordSuccess(long ms){success.increment();latencyMs.add(ms);}
        void recordFailure(long ms){failure.increment();latencyMs.add(ms);}
        JobMetrics snapshot(){return new JobMetrics(success.sum(),failure.sum(),latencyMs.sum());}
    }

    public static class SchedulerConfig {
        public int coreThreads=2,maxThreads=8; public double maxJobsPerSecond=100,burstCapacity=10;
        public int queueCapacity=1000; public long shutdownTimeoutMs=5000;
        public SchedulerConfig coreThreads(int n){coreThreads=n;return this;}
        public SchedulerConfig maxThreads(int n){maxThreads=n;return this;}
        public SchedulerConfig maxJobsPerSecond(double r){maxJobsPerSecond=r;return this;}
        public SchedulerConfig burstCapacity(double b){burstCapacity=b;return this;}
        public SchedulerConfig queueCapacity(int c){queueCapacity=c;return this;}
        public SchedulerConfig shutdownTimeoutMs(long ms){shutdownTimeoutMs=ms;return this;}
    }

    private static class PendingJob implements Comparable<PendingJob> {
        final Job job; final JobHandle handle; final long readyAtMs;
        PendingJob(Job j,JobHandle h,long r){job=j;handle=h;readyAtMs=r;}
        @Override public int compareTo(PendingJob o){int c=Long.compare(readyAtMs,o.readyAtMs); return c!=0?c:Integer.compare(o.job.priority,job.priority);}
    }

    private final SchedulerConfig config;
    private final ThreadPoolExecutor executor;
    private final PriorityBlockingQueue<PendingJob> queue;
    private final ConcurrentHashMap<String,JobTypeMetrics> metrics=new ConcurrentHashMap<>();
    private final AtomicReference<SchedulerStatus> status=new AtomicReference<>(SchedulerStatus.RUNNING);
    private volatile double tokens; private volatile long lastRefillNanos; private final Object rateLock=new Object();
    private Thread dispatcher;

    public MiniJobScheduler(SchedulerConfig cfg){
        this.config=cfg; this.queue=new PriorityBlockingQueue<>(cfg.queueCapacity);
        this.tokens=cfg.burstCapacity; this.lastRefillNanos=System.nanoTime();
        this.executor=new ThreadPoolExecutor(cfg.coreThreads,cfg.maxThreads,60,TimeUnit.SECONDS,new LinkedBlockingQueue<>());
        startDispatcher();
    }

    public JobHandle submit(Job job){
        if(status.get()!=SchedulerStatus.RUNNING)throw new IllegalStateException("scheduler is not running");
        if(queue.size()>=config.queueCapacity)throw new RejectedExecutionException("scheduler queue is full");
        JobHandle handle=new JobHandle(job.id);queue.offer(new PendingJob(job,handle,System.currentTimeMillis()+job.delayMs));return handle;
    }
    public Map<String,JobMetrics> getMetrics(){
        Map<String,JobMetrics> result=new HashMap<>();metrics.forEach((type,value)->result.put(type,value.snapshot()));return Collections.unmodifiableMap(result);
    }
    public SchedulerStatus getSchedulerStatus(){return status.get();}
    public void shutdown() throws InterruptedException{
        SchedulerStatus previous=status.getAndSet(SchedulerStatus.SHUTTING_DOWN);if(previous==SchedulerStatus.TERMINATED)return;
        for(PendingJob pending:queue)pending.handle.cancel();queue.clear();
        if(dispatcher!=null){dispatcher.interrupt();dispatcher.join(config.shutdownTimeoutMs);}
        executor.shutdown();if(!executor.awaitTermination(config.shutdownTimeoutMs,TimeUnit.MILLISECONDS))executor.shutdownNow();status.set(SchedulerStatus.TERMINATED);
    }
    public void shutdownNow(){
        if(status.getAndSet(SchedulerStatus.SHUTTING_DOWN)==SchedulerStatus.TERMINATED)return;
        for(PendingJob pending:queue)pending.handle.cancel();queue.clear();if(dispatcher!=null)dispatcher.interrupt();executor.shutdownNow();status.set(SchedulerStatus.TERMINATED);
    }
    private void startDispatcher(){
        dispatcher=new Thread(()->{
            while(status.get()==SchedulerStatus.RUNNING){
                try{
                    PendingJob pending=queue.poll(100,TimeUnit.MILLISECONDS);if(pending==null)continue;
                    if(pending.handle.isCancelled())continue;
                    long wait=pending.readyAtMs-System.currentTimeMillis();if(wait>0){queue.offer(pending);Thread.sleep(Math.min(wait,50));continue;}
                    acquireToken();
                    if(!pending.handle.isCancelled()&&status.get()==SchedulerStatus.RUNNING)executor.execute(()->executeJob(pending));
                }catch(InterruptedException e){Thread.currentThread().interrupt();break;}catch(RejectedExecutionException ignored){break;}
            }
        },"mini-job-dispatcher");dispatcher.setDaemon(true);dispatcher.start();
    }
    private void executeJob(PendingJob pj){
        if(pj.handle.isCancelled())return;pj.handle.markRunning();if(pj.handle.isCancelled())return;
        long started=System.nanoTime();JobTypeMetrics typeMetrics=metrics.computeIfAbsent(pj.job.type,k->new JobTypeMetrics());
        try{String result=pj.job.work.call();long ms=TimeUnit.NANOSECONDS.toMillis(System.nanoTime()-started);typeMetrics.recordSuccess(ms);if(pj.job.periodMs>0&&status.get()==SchedulerStatus.RUNNING&&!pj.handle.isCancelled()){pj.handle.status.compareAndSet(JobStatus.RUNNING,JobStatus.PENDING);queue.offer(new PendingJob(pj.job,pj.handle,System.currentTimeMillis()+pj.job.periodMs));}else pj.handle.markDone(result);}
        catch(Throwable error){long ms=TimeUnit.NANOSECONDS.toMillis(System.nanoTime()-started);typeMetrics.recordFailure(ms);pj.handle.markFailed(error);}
    }
    private void acquireToken() throws InterruptedException{
        synchronized(rateLock){while(true){long now=System.nanoTime();tokens=Math.min(config.burstCapacity,tokens+(now-lastRefillNanos)/1e9*config.maxJobsPerSecond);lastRefillNanos=now;if(tokens>=1){tokens-=1;return;}long nanos=(long)Math.ceil((1-tokens)/config.maxJobsPerSecond*1_000_000_000.0);TimeUnit.NANOSECONDS.sleep(nanos);}}
    }
}
