package com.concurrency.advanced.p46;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
/**
 * Problem 46 – Concurrent Trie
 * Node: ConcurrentHashMap<Character,Node> children; volatile boolean isEnd.
 * Thread safety: computeIfAbsent for node creation (atomic); volatile isEnd for visibility.
 *
 * TODO insert(word):         walk chars; computeIfAbsent each; if(!node.isEnd){isEnd=true; count++}
 * TODO search(word):         walk to end node; node!=null && node.isEnd
 * TODO startsWith(prefix):   walk to prefix node; node!=null
 * TODO delete(word):         deleteHelper(root,word,0)
 * TODO wordsWithPrefix(pfx): findNode(pfx); if null return []; dfsCollect from that node
 * TODO clear():              root.children.clear(); wordCount.set(0)
 * deleteHelper: depth==len→clear isEnd,count--,return children.isEmpty;
 *               recurse; if shouldPrune→children.remove; return !isEnd&&children.isEmpty
 * dfsCollect:   if isEnd add current; recurse each child appending char
 */
public class ConcurrentTrie {
    static class Node {
        final ConcurrentHashMap<Character,Node> children = new ConcurrentHashMap<>();
        volatile boolean isEnd = false;
    }
    private final Node root = new Node();
    private final AtomicInteger wordCount = new AtomicInteger(0);
    public void insert(String word){Objects.requireNonNull(word,"word");Node n=root;for(char c:word.toCharArray())n=n.children.computeIfAbsent(c,k->new Node());synchronized(n){if(!n.isEnd){n.isEnd=true;wordCount.incrementAndGet();}}}
    public boolean search(String word){Node n=findNode(word);return n!=null&&n.isEnd;}
    public boolean startsWith(String prefix){return findNode(prefix)!=null;}
    public synchronized boolean delete(String word){if(!search(word))return false;deleteHelper(root,word,0);return true;}
    public List<String> wordsWithPrefix(String p){Node n=findNode(p);if(n==null)return Collections.emptyList();List<String> result=new ArrayList<>();dfsCollect(n,new StringBuilder(p),result);Collections.sort(result);return result;}
    public int wordCount()                       { return wordCount.get(); }
    public synchronized void clear(){root.children.clear();root.isEnd=false;wordCount.set(0);}
    private Node findNode(String s) {
        Node n=root; for(char c:s.toCharArray()){n=n.children.get(c); if(n==null) return null;} return n;
    }
    private boolean deleteHelper(Node n,String w,int d){if(d==w.length()){if(n.isEnd){n.isEnd=false;wordCount.decrementAndGet();}return n.children.isEmpty();}char c=w.charAt(d);Node child=n.children.get(c);if(child==null)return false;if(deleteHelper(child,w,d+1))n.children.remove(c,child);return !n.isEnd&&n.children.isEmpty();}
    private void dfsCollect(Node n,StringBuilder sb,List<String> res){if(n.isEnd)res.add(sb.toString());for(Map.Entry<Character,Node> e:n.children.entrySet()){sb.append(e.getKey());dfsCollect(e.getValue(),sb,res);sb.setLength(sb.length()-1);}}
}
