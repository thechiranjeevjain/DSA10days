package org.chijai.design.lld;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;

public final class TopRatedFoodOutlets {
    private static final URI DEFAULT_ENDPOINT = URI.create("https://jsonmock.hackerrank.com/api/food_outlets");
    private static final int MAX_PAGES = 10_000;
    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private TopRatedFoodOutlets() {}

    public static List<String> getTopRatedFoodOutlets(String city) {
        return getTopRatedFoodOutlets(city, DEFAULT_ENDPOINT, CLIENT);
    }

    /** Endpoint is a bare HTTP(S) URL without a query or a fragment. */
    public static List<String> getTopRatedFoodOutlets(String city, URI endpoint, HttpClient client) {
        return bestAcrossPages(city, (name, page) -> {
            String encoded = URLEncoder.encode(name, StandardCharsets.UTF_8);
            URI uri = URI.create(endpoint + "?city=" + encoded + "&page=" + page);
            HttpRequest request = HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(10)).GET().build();
            try {
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                if (response.statusCode() != 200) {
                    throw new IllegalStateException("HTTP " + response.statusCode() + " on page " + page);
                }
                return response.body();
            } catch (IOException e) {
                throw new UncheckedIOException("HTTP read failed on page " + page, e);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("HTTP read interrupted on page " + page, e);
            }
        });
    }

    @FunctionalInterface
    public interface PageSource {
        String fetch(String city, int pageNumber);
    }

    public record Outlet(long id, String name, BigDecimal rating, int votes, int cost) {}

    private static final class Best {
        private BigDecimal rating;
        private final List<String> names = new ArrayList<>();

        void accept(Outlet outlet) {
            int comparison = rating == null ? 1 : outlet.rating().compareTo(rating);
            if (comparison > 0) {
                rating = outlet.rating();
                names.clear();
            }
            if (comparison >= 0) {
                names.add(outlet.name());
            }
        }
    }

    public static List<String> bestAcrossPages(String city, PageSource source) {
        Best best = new Best();
        visit(city, source, best::accept);
        return List.copyOf(best.names);
    }

    public static List<String> twoPass(String city, PageSource source) {
        List<Outlet> outlets = readAll(city, source);
        BigDecimal max = null;
        for (Outlet outlet : outlets) {
            if (max == null || outlet.rating().compareTo(max) > 0) {
                max = outlet.rating();
            }
        }
        List<String> result = new ArrayList<>();
        for (Outlet outlet : outlets) {
            if (outlet.rating().compareTo(max) == 0) {
                result.add(outlet.name());
            }
        }
        return result;
    }

    public static List<Outlet> readAll(String city, PageSource source) {
        List<Outlet> outlets = new ArrayList<>();
        visit(city, source, outlets::add);
        return outlets;
    }

    public static int countMatching(String city, PageSource source, Predicate<Outlet> filter) {
        int[] count = {0};
        visit(city, source, outlet -> {
            if (filter.test(outlet)) {
                count[0]++;
            }
        });
        return count[0];
    }

    private static void visit(String city, PageSource source, Consumer<Outlet> consumer) {
        int pages = 1;
        for (int number = 1; number <= pages; number++) {
            String body = source.fetch(city, number);
            try {
                JsonObject json = JsonParser.parseString(body).getAsJsonObject();
                int reported = json.get("total_pages").getAsBigDecimal().intValueExact();
                int actual = json.get("page").getAsBigDecimal().intValueExact();
                if (reported < 0 || reported > MAX_PAGES || actual != number
                        || (number > 1 && reported != pages)) {
                    throw new IllegalArgumentException("inconsistent page metadata");
                }
                pages = reported;
                JsonArray data = json.getAsJsonArray("data");
                if (pages == 0 && !data.isEmpty()) {
                    throw new IllegalArgumentException("records despite zero pages");
                }
                for (JsonElement element : data) {
                    JsonObject item = element.getAsJsonObject();
                    JsonObject userRating = item.getAsJsonObject("user_rating");
                    BigDecimal rating = userRating.get("average_rating").getAsBigDecimal();
                    if (rating.signum() < 0 || rating.compareTo(BigDecimal.valueOf(5)) > 0) {
                        throw new IllegalArgumentException("rating outside 0..5");
                    }
                    JsonElement name = item.get("name");
                    if (!name.getAsJsonPrimitive().isString()) {
                        throw new IllegalArgumentException("name is not a string");
                    }
                    // The assessment requires only name and rating. Optional practice fields default to zero.
                    long id = item.has("id") ? item.get("id").getAsBigDecimal().longValueExact() : 0;
                    int votes = optionalInt(userRating, "votes");
                    int cost = optionalInt(item, "estimated_cost");
                    consumer.accept(new Outlet(id, name.getAsString(), rating, votes, cost));
                }
            } catch (RuntimeException e) {
                throw new IllegalArgumentException("Invalid outlet response on page " + number, e);
            }
        }
    }

    private static int optionalInt(JsonObject object, String key) {
        return object.has(key) ? object.get(key).getAsBigDecimal().intValueExact() : 0;
    }

    /** Return all ties at kth rating, in encounter order. Caller provides a replayable list. */
    public static List<Outlet> topKWithTies(List<Outlet> outlets, int k) {
        if (k < 1) {
            throw new IllegalArgumentException("k must be positive");
        }
        PriorityQueue<BigDecimal> top = new PriorityQueue<>();
        for (Outlet outlet : outlets) {
            top.add(outlet.rating());
            if (top.size() > k) {
                top.remove();
            }
        }
        if (top.isEmpty()) {
            return List.of();
        }
        BigDecimal cutoff = top.element();
        List<Outlet> result = new ArrayList<>();
        for (Outlet outlet : outlets) {
            if (outlet.rating().compareTo(cutoff) >= 0) {
                result.add(outlet);
            }
        }
        return result;
    }

    /** Ratings descend, then votes descend, then cost ascends. Exact ties preserve input order. */
    public static List<Outlet> ranked(List<Outlet> outlets) {
        Comparator<Outlet> byVotes = Comparator.comparingInt(Outlet::votes).reversed();
        List<Outlet> result = new ArrayList<>(outlets);
        result.sort(Comparator.comparing(Outlet::rating).reversed()
                .thenComparing(byVotes).thenComparingInt(Outlet::cost));
        return result;
    }

    /** Require actual IDs under this variation's contract. */
    public static List<Outlet> firstPerId(List<Outlet> outlets) {
        Set<Long> seen = new HashSet<>();
        List<Outlet> result = new ArrayList<>();
        for (Outlet outlet : outlets) {
            if (seen.add(outlet.id())) {
                result.add(outlet);
            }
        }
        return result;
    }
}
