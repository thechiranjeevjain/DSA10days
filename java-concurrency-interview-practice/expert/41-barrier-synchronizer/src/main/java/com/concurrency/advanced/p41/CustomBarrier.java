package com.concurrency.advanced.p41;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;
/**
 * Problem 41 – Custom Barrier Synchronizer
 * Reusable CyclicBarrier built from ReentrantLock + Condition.
 *
 * State: count (arrived), generation (increments per trip), broken flag.
 * TODO await():       lock; ++count; if count==parties → run action, signalAll, reset count, generation++
 *                     else loop: while gen unchanged && !broken && count<parties → condition.await()
 *                     if broken → throw BrokenBarrierException
 * TODO await(ms):     same but use condition.awaitNanos(ns); throw TimeoutException
 * TODO reset():       lock; broken=true; signalAll; broken=false; count=0; generation++
 */
public class CustomBarrier {
    private final int parties;
    private final Runnable barrierAction;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition trip = lock.newCondition();
    private int count=0, generation=0;
    private int lastResetGeneration=-1;
    private volatile boolean broken=false;
    public CustomBarrier(int parties) { this(parties,null); }
    public CustomBarrier(int parties, Runnable action) {
        if (parties<=0) throw new IllegalArgumentException(); this.parties=parties; this.barrierAction=action;
    }
    public int await() throws InterruptedException, BrokenBarrierException {
        lock.lockInterruptibly();
        try {
            if(broken) throw new BrokenBarrierException();
            int currentGeneration=generation;
            int arrivalIndex=parties-++count;
            if(arrivalIndex==0){tripBarrier();return 0;}
            while(currentGeneration==generation&&!broken){
                try{trip.await();}catch(InterruptedException e){breakBarrier();throw e;}
            }
            if(broken||currentGeneration==lastResetGeneration)throw new BrokenBarrierException();
            return arrivalIndex;
        }finally{lock.unlock();}
    }
    public int await(long ms) throws InterruptedException,BrokenBarrierException,TimeoutException{
        long nanos=TimeUnit.MILLISECONDS.toNanos(ms);
        lock.lockInterruptibly();
        try{
            if(broken)throw new BrokenBarrierException();
            int currentGeneration=generation;
            int arrivalIndex=parties-++count;
            if(arrivalIndex==0){tripBarrier();return 0;}
            while(currentGeneration==generation&&!broken){
                if(nanos<=0){breakBarrier();throw new TimeoutException();}
                try{nanos=trip.awaitNanos(nanos);}catch(InterruptedException e){breakBarrier();throw e;}
            }
            if(broken||currentGeneration==lastResetGeneration)throw new BrokenBarrierException();
            return arrivalIndex;
        }finally{lock.unlock();}
    }
    public void reset(){lock.lock();try{lastResetGeneration=generation;count=0;generation++;broken=false;trip.signalAll();}finally{lock.unlock();}}
    public boolean isBroken() { return broken; }
    public int getNumberWaiting() { lock.lock(); try{ return count; }finally{ lock.unlock(); } }
    public int getParties() { return parties; }
    private void tripBarrier(){
        try{if(barrierAction!=null)barrierAction.run();}
        catch(RuntimeException e){breakBarrier();throw e;}
        count=0;generation++;trip.signalAll();
    }
    private void breakBarrier(){broken=true;count=0;generation++;trip.signalAll();}
}
