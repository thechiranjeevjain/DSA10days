package com.concurrency.advanced.p44;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
/**
 * Problem 44 – Rate-Limited Executor (Token Bucket, lazy refill)
 *
 * TokenBucketRateLimiter: tokens start at burstCapacity; refill lazily on each acquire().
 *   refill(): elapsed=(now-lastRefillNanos)/1e9; tokens=min(burst,tokens+elapsed*rate); update lastRefill
 *   TODO acquire():          loop: refill(); if tokens>=1 → tokens--; return; else sleep(waitNanos)
 *   TODO tryAcquire():       refill(); if tokens>=1 → tokens--; return true; else false
 *   TODO tryAcquire(ms):     deadline loop; refill(); if tokens>=1 → consume; return true; else sleep; check deadline
 *
 * RateLimitedExecutor:
 *   TODO execute(task):  try{limiter.acquire(); executor.execute(task);}catch(IE){rejectedCount++; restore interrupt}
 *   TODO submit(task):   same but return executor.submit(task) or failedFuture on interrupt
 *   TODO shutdown():     executor.shutdown(); awaitTermination(5s)
 */
public class RateLimitedExecutor {
    private final TokenBucketRateLimiter limiter;
    private final ExecutorService executor;
    private final AtomicLong rejectedCount = new AtomicLong(0);
    public RateLimitedExecutor(int threads, double rate, double burst) {
        this.limiter=new TokenBucketRateLimiter(rate,burst);
        this.executor=Executors.newFixedThreadPool(threads);
    }
    public void execute(Runnable task){try{limiter.acquire();executor.execute(task);}catch(InterruptedException e){rejectedCount.incrementAndGet();Thread.currentThread().interrupt();}}
    public Future<?> submit(Runnable task){try{limiter.acquire();return executor.submit(task);}catch(InterruptedException e){rejectedCount.incrementAndGet();Thread.currentThread().interrupt();CompletableFuture<Void> failed=new CompletableFuture<>();failed.completeExceptionally(e);return failed;}}
    public long getRejectedCount() { return rejectedCount.get(); }
    public void shutdown() throws InterruptedException{executor.shutdown();if(!executor.awaitTermination(5,TimeUnit.SECONDS))executor.shutdownNow();}

    public static class TokenBucketRateLimiter {
        private final double rate, burst;
        private double tokens;
        private long lastNanos;
        public TokenBucketRateLimiter(double rate, double burst) {
            if(rate<=0||burst<=0)throw new IllegalArgumentException("rate and burst must be positive");
            this.rate=rate; this.burst=burst; this.tokens=burst; this.lastNanos=System.nanoTime();
        }
        public synchronized void acquire() throws InterruptedException{while(true){refill();if(tokens>=1){tokens-=1;return;}sleepNanos((long)Math.ceil((1-tokens)/rate*1_000_000_000.0));}}
        public synchronized boolean tryAcquire(){refill();if(tokens>=1){tokens-=1;return true;}return false;}
        public synchronized boolean tryAcquire(long ms)throws InterruptedException{long deadline=System.nanoTime()+TimeUnit.MILLISECONDS.toNanos(ms);while(true){refill();if(tokens>=1){tokens-=1;return true;}long left=deadline-System.nanoTime();if(left<=0)return false;long needed=(long)Math.ceil((1-tokens)/rate*1_000_000_000.0);sleepNanos(Math.min(left,needed));}}
        public synchronized double getAvailableTokens(){refill();return tokens;}
        private void sleepNanos(long nanos)throws InterruptedException{if(nanos<=0)return;TimeUnit.NANOSECONDS.sleep(nanos);}
        private void refill() {
            long now=System.nanoTime(); tokens=Math.min(burst,tokens+(now-lastNanos)/1e9*rate); lastNanos=now;
        }
    }
}
