package com.concurrency.advanced.p48;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
/**
 * Problem 48 – Thread Confinement: DateFormatterPool + ConfinedWorkerPool
 *
 * DateFormatterPool: ConfinedResourcePool<SimpleDateFormat>
 *   TODO constructor: pool = new ConfinedResourcePool<>(()->new SimpleDateFormat(pattern))
 *   TODO format(date): pool.get().format(date)
 *   TODO parse(text):  pool.get().parse(text)
 *
 * ConfinedWorkerPool: each thread owns a private R initialized in ThreadFactory.
 *   TODO constructor: ThreadFactory sets threadLocal.set(factory.get()) in each new thread
 *   TODO submit(fn):  executor.submit(()->fn.apply(threadLocal.get()))
 */
public class DateFormatterPool {
    private final ConfinedResourcePool<SimpleDateFormat> pool;
    public DateFormatterPool(String pattern){pool=new ConfinedResourcePool<>(()->new SimpleDateFormat(pattern));}
    public String format(Date d){return pool.get().format(d);}
    public Date parse(String s)throws ParseException{return pool.get().parse(s);}
    public int getInstanceCount() { return pool.getInstanceCount(); }
}
class ConfinedWorkerPool<R> {
    private final ExecutorService executor;
    private final ThreadLocal<R> threadLocal = new ThreadLocal<>();
    public ConfinedWorkerPool(int threads,Supplier<R> factory){ThreadFactory tf=r->new Thread(()->{threadLocal.set(factory.get());try{r.run();}finally{threadLocal.remove();}});executor=Executors.newFixedThreadPool(threads,tf);}
    public <T> Future<T> submit(Function<R,T> fn){return executor.submit(()->fn.apply(threadLocal.get()));}
    public void shutdown()throws InterruptedException{executor.shutdown();if(!executor.awaitTermination(5,TimeUnit.SECONDS))executor.shutdownNow();}
}
