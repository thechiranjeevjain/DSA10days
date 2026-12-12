package com.concurrency.advanced.p49;
import java.util.*;
import java.util.concurrent.*;
/**
 * Problem 49 – Advanced Parallel Merge Sort
 * Generic parallel merge sort using ForkJoinPool.
 * Does NOT mutate the input; returns a sorted copy.
 *
 * TODO sort(array,cmp,pool):  copy array; invoke SortTask; return sorted copy
 * TODO SortTask.compute():    if size<=threshold: Arrays.sort(segment)
 *                             else: fork left; compute right; join left;
 *                                   sequentialMerge into temp; arraycopy back
 * TODO sequentialMerge(src,lo,mid,hi,dest,cmp): two-pointer merge
 * TODO adaptiveThreshold(n):  Math.max(1024, n/(4*availableProcessors))
 * TODO binarySearch(src,from,to,key,cmp): first index where src[i]>=key
 */
public class ParallelMergeSortAdvanced<T> {
    private static final int MERGE_THRESHOLD = 512;
    @SuppressWarnings("unchecked")
    public T[] sort(T[] array, Comparator<T> cmp, ForkJoinPool pool) {
        T[] copy=array.clone();
        T[] temp=array.clone();
        if(copy.length>1)pool.invoke(new SortTask<>(copy,temp,0,copy.length,cmp,adaptiveThreshold(copy.length)));
        return copy;
    }
    public static int adaptiveThreshold(int n) {
        return Math.max(1024,n/(4*Math.max(1,Runtime.getRuntime().availableProcessors())));
    }
    static class SortTask<T> extends RecursiveAction {
        private final T[] array,temp; private final int lo,hi; private final Comparator<T> cmp; private final int threshold;
        SortTask(T[] a,T[] t,int lo,int hi,Comparator<T> c,int th){array=a;temp=t;this.lo=lo;this.hi=hi;cmp=c;threshold=th;}
        @Override protected void compute(){int size=hi-lo;if(size<=threshold){Arrays.sort(array,lo,hi,cmp);return;}int mid=(lo+hi)>>>1;SortTask<T> left=new SortTask<>(array,temp,lo,mid,cmp,threshold);SortTask<T> right=new SortTask<>(array,temp,mid,hi,cmp,threshold);invokeAll(left,right);sequentialMerge(array,lo,mid,hi,temp,cmp);System.arraycopy(temp,lo,array,lo,size);}
    }
    static <T> void sequentialMerge(T[] src,int lo,int mid,int hi,T[] dest,Comparator<T> cmp) {
        int i=lo,j=mid,k=lo;while(i<mid&&j<hi)dest[k++]=cmp.compare(src[i],src[j])<=0?src[i++]:src[j++];while(i<mid)dest[k++]=src[i++];while(j<hi)dest[k++]=src[j++];
    }
    static <T> int binarySearch(T[] src,int from,int to,T key,Comparator<T> cmp) {
        int low=from,high=to;while(low<high){int mid=(low+high)>>>1;if(cmp.compare(src[mid],key)<0)low=mid+1;else high=mid;}return low;
    }
}
