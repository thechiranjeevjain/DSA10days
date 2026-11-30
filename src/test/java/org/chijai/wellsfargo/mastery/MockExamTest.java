package org.chijai.wellsfargo.mastery;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.chijai.day1.Arrays.session4.Intervals.TeamFormation;
import org.chijai.day9.dp.session2.SubsetVariations;
import org.chijai.design.lld.MessageDelivery;
import org.chijai.design.lld.TopRatedFoodOutlets;
import java.math.BigDecimal;
import java.util.List;
import java.util.OptionalLong;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MockExamTest {
    @Test
    void mock1VisibleAndEdgeCases() {
        assertTrue(SubsetVariations.reachesExactly(List.of(6,4,8), 10));
        assertFalse(SubsetVariations.reachesExactly(List.of(3,3), 5));
        assertArrayEquals(new int[]{3,2,2}, TeamFormation.teamSizes(List.of(1,3,4), List.of(10,3,5)));
        assertEquals(2, TeamFormation.simultaneous(List.of(1,2,4), List.of(3,5,6)));
        assertEquals(2, TeamFormation.simultaneous(List.of(0,1), List.of(1,1)));
        assertEquals(1, TeamFormation.halfOpenTeam(List.of(0,1,1), List.of(1,2,1)));
        assertEquals(0, TeamFormation.halfOpenTeam(List.of(1), List.of(1)));
        assertEquals(List.of("true","true","true","false","true"), MessageDelivery.atMost(
                List.of(0,1,3,5,6), List.of("x","x","y","x","x"), 5, 2));
        assertEquals(List.of("true","false"), MessageDelivery.atMost(List.of(1,1), List.of("x","x"), 0, 1));
        var pages = source(List.of(outlet(1,"A","4.6",5,20), outlet(2,"B","4.4",10,5)),
                List.of(outlet(3,"C","4.90",4,8), outlet(4,"D","4.50",5,10)));
        BigDecimal cutoff = new BigDecimal("4.5");
        assertEquals(2, TopRatedFoodOutlets.countMatching("X", pages,
                o -> o.rating().compareTo(cutoff) >= 0 && o.votes() >= 5));
    }

    @Test
    void mock2VisibleAndEdgeCases() {
        assertEquals(1, SubsetVariations.closestDistance(new int[]{-8,6,4}, 5));
        assertEquals(0, SubsetVariations.closestDistance(new int[]{Integer.MIN_VALUE}, Integer.MIN_VALUE));
        assertEquals(3, TeamFormation.connected(List.of(1,2,3,7), List.of(2,3,4,8)));
        assertEquals(OptionalLong.of(2), SubsetVariations.exactlyK(new int[]{-2,4,9}, 6, 2));
        assertEquals(OptionalLong.empty(), SubsetVariations.exactlyK(new int[]{2}, 1, 1));
        assertEquals(OptionalLong.of(-2), SubsetVariations.exactlyK(new int[]{-2,4}, -1, 1));
        assertEquals(List.of("true","false","true","true"), MessageDelivery.expiring(
                List.of(1,3,4,9), List.of("q","q","q","r"), 2));
        var tenant = new MessageDelivery.MessageKey("a#b","c","x");
        assertEquals(List.of("true","true","false"), MessageDelivery.scoped(List.of(1,1,2), List.of(
                tenant, new MessageDelivery.MessageKey("a","b#c","x"), tenant), 5));
        var pages = source(List.of(outlet(1,"a","4.0",0,0), outlet(2,"b","4.9",0,0)),
                List.of(outlet(3,"c","4.00",0,0), outlet(4,"d","3.9",0,0)));
        assertEquals(List.of("a","b","c"), names(TopRatedFoodOutlets.topKWithTies(
                TopRatedFoodOutlets.readAll("X", pages), 2)));
        assertEquals(List.of(), TopRatedFoodOutlets.topKWithTies(List.of(), 20));
    }

    @Test
    void mock3VisibleAndEdgeCases() {
        assertEquals(List.of(0,3), SubsetVariations.selectedIndices(List.of(7,3,8,5), 12));
        assertEquals(List.of(), SubsetVariations.selectedIndices(List.of(10), 9));
        assertEquals(4, SubsetVariations.countSubsets(new int[]{-1,2,2}, 1, false));
        assertEquals(4, SubsetVariations.countSubsets(new int[]{0,0}, 0, false));
        List<Integer> start = List.of(1,2,3,4);
        List<Integer> end = List.of(2,3,4,5);
        assertEquals(List.of(1,2), TeamFormation.leaders(start, end));
        assertEquals(List.of(0,1,2), TeamFormation.members(start, end));
        assertEquals(List.of("true","true","false","false"), MessageDelivery.eventTimeBatch(
                List.of(8,1,3,1), List.of("x","x","x","x"), 5));
        var pages = source(List.of(outlet(1,"a","4.5",5,10), outlet(2,"b","4.5",5,7)),
                List.of(outlet(1,"c","5",10,3), outlet(3,"d","4.7",2,15)));
        assertEquals(List.of("d","b","a"), names(TopRatedFoodOutlets.ranked(
                TopRatedFoodOutlets.firstPerId(TopRatedFoodOutlets.readAll("X", pages)))));
    }

    private static List<String> names(List<TopRatedFoodOutlets.Outlet> outlets) {
        return outlets.stream().map(TopRatedFoodOutlets.Outlet::name).toList();
    }

    private static JsonObject outlet(int id, String name, String value, int votes, int cost) {
        var row = new JsonObject();
        row.addProperty("id", id);
        row.addProperty("name", name);
        row.addProperty("estimated_cost", cost);
        var rating = new JsonObject();
        rating.addProperty("average_rating", new BigDecimal(value));
        rating.addProperty("votes", votes);
        row.add("user_rating", rating);
        return row;
    }

    private static TopRatedFoodOutlets.PageSource source(List<JsonObject> first, List<JsonObject> second) {
        return (city, page) -> {
            var body = new JsonObject();
            body.addProperty("page", page);
            body.addProperty("total_pages", 2);
            var data = new JsonArray();
            (page == 1 ? first : second).forEach(data::add);
            body.add("data", data);
            return body.toString();
        };
    }
}
