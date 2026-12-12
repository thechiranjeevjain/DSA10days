package org.chijai.concurrency;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Phaser;

/**
 * LeetCode 1242 - Web Crawler Multithreaded.
 *
 * <p>The phaser tracks a task tree whose size is not known in advance. A child
 * registers before its parent deregisters, so completion cannot be observed
 * while discovered URLs are still queued or running.</p>
 */
public class WebCrawlerMultithreaded {

    private static final int WORKER_COUNT = Math.max(
            2,
            Math.min(16, Runtime.getRuntime().availableProcessors()));

    @FunctionalInterface
    public interface HtmlParser {
        List<String> getUrls(String url);
    }

    public List<String> crawl(String startUrl, HtmlParser htmlParser) {
        String requiredHost = hostOf(startUrl);
        Set<String> visited = ConcurrentHashMap.newKeySet();
        Phaser tasks = new Phaser(1);
        ExecutorService workers = Executors.newFixedThreadPool(WORKER_COUNT);

        visited.add(startUrl);
        try {
            submit(startUrl, requiredHost, htmlParser, visited, tasks, workers);
            tasks.arriveAndAwaitAdvance();
        } finally {
            workers.shutdown();
        }

        return new ArrayList<>(visited);
    }

    private void submit(
            String url,
            String requiredHost,
            HtmlParser htmlParser,
            Set<String> visited,
            Phaser tasks,
            ExecutorService workers) {

        tasks.register();
        try {
            workers.execute(() -> {
                try {
                    for (String discoveredUrl : htmlParser.getUrls(url)) {
                        if (requiredHost.equals(hostOf(discoveredUrl))
                                && visited.add(discoveredUrl)) {
                            submit(discoveredUrl, requiredHost, htmlParser,
                                    visited, tasks, workers);
                        }
                    }
                } finally {
                    tasks.arriveAndDeregister();
                }
            });
        } catch (RuntimeException exception) {
            tasks.arriveAndDeregister();
            throw exception;
        }
    }

    private static String hostOf(String url) {
        String host = URI.create(url).getHost();
        if (host == null) {
            throw new IllegalArgumentException("URL has no host: " + url);
        }
        return host.toLowerCase(Locale.ROOT);
    }
}
