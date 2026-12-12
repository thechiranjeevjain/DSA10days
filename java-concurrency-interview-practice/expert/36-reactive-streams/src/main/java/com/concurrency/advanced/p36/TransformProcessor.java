package com.concurrency.advanced.p36;
import java.util.concurrent.Flow;
import java.util.function.Function;
/**
 * Problem 36 – Reactive Streams: TransformProcessor
 * Mid-stream transformer applying Function<T,R> to each item.
 *
 * TODO subscribe(downstream): store downstream; give it a forwarding Subscription.
 * TODO onSubscribe(upSub):    store upstream subscription.
 * TODO onNext(item):          downstream.onNext(transform.apply(item)).
 * TODO onComplete/onError:    forward to downstream.
 */
public class TransformProcessor<T, R> implements Flow.Processor<T, R> {
    private final Function<T, R>        transform;
    private Flow.Subscription            upSub;
    private Flow.Subscriber<? super R>  downstream;
    public TransformProcessor(Function<T, R> transform) { this.transform = transform; }
    @Override public void subscribe(Flow.Subscriber<? super R> s) {
        downstream = s;
        s.onSubscribe(new Flow.Subscription() {
            public void request(long n) { if (upSub != null) upSub.request(n); }
            public void cancel() { if (upSub != null) upSub.cancel(); }
        });
    }
    @Override public void onSubscribe(Flow.Subscription s) { upSub = s; }
    @Override public void onNext(T item) {
        try { downstream.onNext(transform.apply(item)); }
        catch (Throwable error) { upSub.cancel(); downstream.onError(error); }
    }
    @Override public void onComplete() { downstream.onComplete(); }
    @Override public void onError(Throwable t) { downstream.onError(t); }
}
