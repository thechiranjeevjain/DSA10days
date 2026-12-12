package com.concurrency.advanced.p39;
import java.util.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Function;
/**
 * Problem 39 – Concurrent LRU Cache
 * Backed by LinkedHashMap(accessOrder=true) + ReentrantReadWriteLock.
 *
 * TODO get(key):              write lock (get() mutates LRU order); cache.get(key)
 * TODO put(key,value):        write lock; cache.put(key,value)
 * TODO computeIfAbsent(k,fn): write lock; check cache.get; if null compute+put; return
 * TODO containsKey(key):      read lock; cache.containsKey(key)
 * TODO size():                read lock; cache.size()
 * TODO evict(key):            write lock; cache.remove(key)
 * TODO getKeysLRUOrder():     read lock; new ArrayList<>(cache.keySet())
 */
public class ConcurrentLRUCache<K,V> {
    private final int capacity;
    private final LinkedHashMap<K,V> cache;
    private final ReentrantReadWriteLock rw = new ReentrantReadWriteLock();
    public ConcurrentLRUCache(int capacity) {
        if (capacity<=0) throw new IllegalArgumentException("capacity must be > 0");
        this.capacity = capacity;
        this.cache = new LinkedHashMap<K,V>(capacity,0.75f,true) {
            @Override protected boolean removeEldestEntry(Map.Entry<K,V> e) { return size()>capacity; }
        };
    }
    public V get(K key) { rw.writeLock().lock();try{return cache.get(key);}finally{rw.writeLock().unlock();} }
    public void put(K key,V value) { rw.writeLock().lock();try{cache.put(key,value);}finally{rw.writeLock().unlock();} }
    public V computeIfAbsent(K key,Function<K,V> fn){rw.writeLock().lock();try{V v=cache.get(key);if(v==null&&!cache.containsKey(key)){v=fn.apply(key);cache.put(key,v);}return v;}finally{rw.writeLock().unlock();}}
    public boolean containsKey(K key){rw.readLock().lock();try{return cache.containsKey(key);}finally{rw.readLock().unlock();}}
    public int size(){rw.readLock().lock();try{return cache.size();}finally{rw.readLock().unlock();}}
    public void evict(K key){rw.writeLock().lock();try{cache.remove(key);}finally{rw.writeLock().unlock();}}
    public List<K> getKeysLRUOrder(){rw.readLock().lock();try{return new ArrayList<>(cache.keySet());}finally{rw.readLock().unlock();}}
}
