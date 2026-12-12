package com.concurrency.advanced.p36;
import java.util.*;
import java.util.concurrent.*;
/**
 * Problem 36 – Reactive Streams: BufferingSubscriber
 * Collects all items; requests Long.MAX_VALUE upfront.
 *
 * TODO onSubscribe: store subscription; call request(Long.MAX_VALUE).
 * TODO onNext:      add item to list.
 * TODO onComplete:  mark done; count down latch.
 * TODO onError:     store error; count down latch.
 * TODO awaitCompletion(ms): latch.await(ms, MILLISECONDS).
 */
public class BufferingSubscriber<T> implements Flow.Subscriber<T> {
    private final List<T>      items = new ArrayList<>();
    private final CountDownLatch done  = new CountDownLatch(1);
    private Flow.Subscription  sub;
    private Throwable          error;
    private volatile boolean   complete;
    @Override public void onSubscribe(Flow.Subscription s)  { sub = s; s.request(Long.MAX_VALUE); }
    @Override public synchronized void onNext(T item)       { items.add(item); }
    @Override public void onComplete()                      { complete = true; done.countDown(); }
    @Override public void onError(Throwable t)              { error = t; done.countDown(); }
    public boolean awaitCompletion(long ms) throws InterruptedException { return done.await(ms, TimeUnit.MILLISECONDS); }
    public synchronized List<T> getItems() { return List.copyOf(items); }
    public boolean isComplete() { return complete; }
    public boolean isError()    { return error != null; }
    public Throwable getError() { return error; }
    public void cancel()        { if (sub != null) sub.cancel(); }
}
