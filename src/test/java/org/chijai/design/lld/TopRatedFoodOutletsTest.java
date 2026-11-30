package org.chijai.design.lld;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class TopRatedFoodOutletsTest {
    @Test
    void changedMaxAndCrossPageTies() throws IOException {
        List<Integer> calls = new ArrayList<>();
        TopRatedFoodOutlets.PageSource source = (city, page) -> {
            calls.add(page);
            return fixture(page);
        };
        assertEquals(List.of("D", "F", "H"), TopRatedFoodOutlets.bestAcrossPages("Offline", source));
        assertEquals(List.of(1, 2, 3), calls);
        assertEquals(List.of("D", "F", "H"), TopRatedFoodOutlets.twoPass("Offline", (city, page) -> fixture(page)));
    }

    @Test
    void zeroRatingsAndEmptyMiddlePage() {
        List<String> pages = List.of(
                page(1, 3, new String[]{"first"}, new int[]{0}),
                page(2, 3, new String[0], new int[0]),
                page(3, 3, new String[]{"second"}, new int[]{0}));
        assertEquals(List.of("first", "second"), TopRatedFoodOutlets.bestAcrossPages("X", (city, n) -> pages.get(n - 1)));
        assertEquals(List.of(), TopRatedFoodOutlets.bestAcrossPages("Empty",
                (city, n) -> page(1, 0, new String[0], new int[0])));
    }

    @Test
    void actualLoopbackHttpEncodesCityAndPreservesPages() throws Exception {
        List<String> received = java.util.Collections.synchronizedList(new ArrayList<>());
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api", exchange -> {
            String raw = exchange.getRequestURI().getRawQuery();
            String[] parts = raw.split("&");
            String actual = URLDecoder.decode(parts[0].substring(5), StandardCharsets.UTF_8);
            int page = Integer.parseInt(parts[1].substring(5));
            received.add(exchange.getRequestMethod() + " " + actual + "/" + page);
            boolean success = !"Fail".equals(actual) || page == 1;
            byte[] body = (success ? fixture(page) : "unavailable").getBytes(StandardCharsets.UTF_8);
            try (exchange) {
                exchange.sendResponseHeaders(success ? 200 : 503, body.length);
                exchange.getResponseBody().write(body);
            }
        });
        server.start();
        try {
            URI endpoint = URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/api");
            HttpClient client = HttpClient.newHttpClient();
            assertEquals(List.of("D", "F", "H"),
                    TopRatedFoodOutlets.getTopRatedFoodOutlets("A & Zürich", endpoint, client));
            assertEquals(List.of("GET A & Zürich/1", "GET A & Zürich/2", "GET A & Zürich/3"), received);
            var error = assertThrows(IllegalStateException.class,
                    () -> TopRatedFoodOutlets.getTopRatedFoodOutlets("Fail", endpoint, client));
            assertTrue(error.getMessage().contains("503 on page 2"));
            assertEquals(List.of("GET Fail/1", "GET Fail/2"), received.subList(3, received.size()));
        } finally {
            server.stop(0);
        }
    }

    @Test
    void failFastAndNameFailingPage() {
        var malformed = assertThrows(IllegalArgumentException.class,
                () -> TopRatedFoodOutlets.bestAcrossPages("X", (city, n) -> n == 1 ? fixture(1) : "{not-json"));
        assertTrue(malformed.getMessage().endsWith("2"));
        assertThrows(IllegalArgumentException.class, () -> TopRatedFoodOutlets.bestAcrossPages(
                "X", (city, n) -> n == 1 ? fixture(1) : page(2, 4, new String[0], new int[0])));
        assertThrows(IllegalArgumentException.class, () -> TopRatedFoodOutlets.bestAcrossPages(
                "X", (city, n) -> page(1, 1, new String[]{"bad"}, new int[]{51})));
    }

    @Test
    void differentialAndOneRequestPerPage() {
        long seed = 916;
        Random random = new Random(seed);
        for (int trial = 0; trial < 180; trial++) {
            List<String> pages = new ArrayList<>();
            int count = random.nextInt(1, 20);
            for (int n = 1; n <= count; n++) {
                int[] rating = random.ints(random.nextInt(1, 16), 0, 51).toArray();
                String[] names = new String[rating.length];
                for (int i = 0; i < names.length; i++) {
                    names[i] = n + "-" + i;
                }
                pages.add(page(n, count, names, rating));
            }
            List<Integer> requested = new ArrayList<>();
            List<String> actual = TopRatedFoodOutlets.bestAcrossPages("Offline", (city, n) -> {
                requested.add(n);
                return pages.get(n - 1);
            });
            String context = "seed=" + seed + " trial=" + trial + " pages=" + pages;
            assertEquals(TopRatedFoodOutlets.twoPass("Offline", (city, n) -> pages.get(n - 1)), actual, context);
            assertEquals(java.util.stream.IntStream.rangeClosed(1, count).boxed().toList(), requested, context);
        }
    }

    @Test
    void variantsPreserveSpecifiedTiePolicies() {
        var all = TopRatedFoodOutlets.readAll("X", (city, n) -> fixture(n));
        assertEquals(List.of("D", "F", "H"), names(TopRatedFoodOutlets.topKWithTies(all, 2)));
        assertEquals(List.of("H", "F", "D"), names(TopRatedFoodOutlets.ranked(all)).subList(0, 3));
        assertEquals(List.of("A"), names(TopRatedFoodOutlets.firstPerId(List.of(all.get(0), all.get(0)))));
    }

    private static List<String> names(List<TopRatedFoodOutlets.Outlet> outlets) {
        return outlets.stream().map(TopRatedFoodOutlets.Outlet::name).toList();
    }

    private static String fixture(int n) {
        try (var stream = TopRatedFoodOutletsTest.class.getResourceAsStream("/mastery/outlets/page-" + n + ".json")) {
            if (stream == null) {
                throw new IllegalArgumentException("missing fixture for page " + n);
            }
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    private static String page(int page, int total, String[] names, int[] tenths) {
        var body = new JsonObject();
        body.addProperty("page", page);
        body.addProperty("total_pages", total);
        var data = new JsonArray();
        for (int i = 0; i < names.length; i++) {
            var outlet = new JsonObject();
            outlet.addProperty("name", names[i]);
            var rating = new JsonObject();
            rating.addProperty("average_rating", tenths[i] / 10.0);
            outlet.add("user_rating", rating);
            data.add(outlet);
        }
        body.add("data", data);
        return body.toString();
    }
}
