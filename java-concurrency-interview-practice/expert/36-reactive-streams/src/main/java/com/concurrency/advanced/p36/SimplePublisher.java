package com.concurrency.advanced.p36;
import java.util.List;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.*;
/**
 * Problem 36 – Reactive Streams: SimplePublisher
 * Publishes a fixed List of items honouring back-pressure via request(n).
 *
 * TODO subscribe(): create a SimpleSubscription and call subscriber.onSubscribe(it).
 * TODO request(n): saturating-add n to demand AtomicLong, then drain().
 * TODO drain():    while demand>0 && index<size && !cancelled → onNext; when exhausted → onComplete.
 * TODO cancel():   set cancelled flag; no further subscriber calls.
 */
public class SimplePublisher<T> implements Flow.Publisher<T> {
    private final List<T> items;
    public SimplePublisher(List<T> items) { this.items = List.copyOf(items); }
    @Override
    public void subscribe(Flow.Subscriber<? super T> subscriber) {
        if (subscriber == null) throw new NullPointerException("subscriber");
        subscriber.onSubscribe(new SimpleSubscription(subscriber));
    }
    private class SimpleSubscription implements Flow.Subscription {
        private final Flow.Subscriber<? super T> sub;
        private final AtomicInteger idx    = new AtomicInteger(0);
        private final AtomicLong    demand = new AtomicLong(0);
        private final AtomicBoolean done   = new AtomicBoolean(false);
        private final AtomicBoolean draining = new AtomicBoolean(false);
        SimpleSubscription(Flow.Subscriber<? super T> s) { sub = s; }
        @Override public void request(long n) {
            if (n <= 0) {
                if (done.compareAndSet(false, true)) sub.onError(new IllegalArgumentException("demand must be positive"));
                return;
            }
            demand.getAndUpdate(current -> current > Long.MAX_VALUE - n ? Long.MAX_VALUE : current + n);
            drain();
        }
        @Override public void cancel() { done.set(true); }
        private void drain() {
            if (!draining.compareAndSet(false, true)) return;
            try {
                while (!done.get() && demand.get() > 0) {
                    int index = idx.getAndIncrement();
                    if (index >= items.size()) {
                        if (done.compareAndSet(false, true)) sub.onComplete();
                        return;
                    }
                    if (demand.get() != Long.MAX_VALUE) demand.decrementAndGet();
                    sub.onNext(items.get(index));
                }
                if (!done.get() && idx.get() >= items.size()
                        && done.compareAndSet(false, true)) sub.onComplete();
            } finally {
                draining.set(false);
                if (!done.get() && demand.get() > 0 && idx.get() < items.size()) drain();
            }
        }
    }
}
