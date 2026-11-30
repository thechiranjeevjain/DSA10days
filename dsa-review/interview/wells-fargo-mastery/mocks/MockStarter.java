import java.util.List;
import java.util.OptionalLong;

/** Copy this file to a scratch folder for the timed mocks. No answer code is referenced. */
final class MockStarter {
    interface PageSource {
        String fetch(String city, int page);
    }

    static boolean exactFill(List<Integer> weights, int capacity) { throw new UnsupportedOperationException(); }
    static int[] connections(List<Integer> starts, List<Integer> ends) { throw new UnsupportedOperationException(); }
    static int peakStaff(List<Integer> starts, List<Integer> ends) { throw new UnsupportedOperationException(); }
    static List<String> quota(List<Integer> times, List<String> keys, int window, int limit) {
        throw new UnsupportedOperationException();
    }
    static int countQualified(String city, PageSource pages) { throw new UnsupportedOperationException(); }

    static long closestCorrection(int[] values, int target) { throw new UnsupportedOperationException(); }
    static int largestConnectedShift(List<Integer> starts, List<Integer> ends) { throw new UnsupportedOperationException(); }
    static OptionalLong fixedCountLoad(int[] values, int capacity, int k) { throw new UnsupportedOperationException(); }
    static List<String> boundedDelivery(List<Integer> times, List<String> keys, int window) {
        throw new UnsupportedOperationException();
    }
    static List<String> bestIncludingTies(String city, PageSource pages, int k) {
        throw new UnsupportedOperationException();
    }

    static List<Integer> loadManifest(List<Integer> weights, int capacity) { throw new UnsupportedOperationException(); }
    static long countEligible(int[] values, int target) { throw new UnsupportedOperationException(); }
    static List<Integer> winningCoordinators(List<Integer> starts, List<Integer> ends) {
        throw new UnsupportedOperationException();
    }
    static List<String> replay(List<Integer> times, List<String> keys, int window) {
        throw new UnsupportedOperationException();
    }
    static List<String> distinctRanked(String city, PageSource pages) { throw new UnsupportedOperationException(); }
}
