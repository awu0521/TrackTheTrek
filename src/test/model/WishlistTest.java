package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class WishlistTest {

    private Wishlist hikesW;
    private ToDoHike hike1;
    private ToDoHike hike2;

    @BeforeEach 
    void setup() {
        hikesW = new Wishlist();
        hike1 = new ToDoHike("Central Park", "Burnaby", 3.0, "2025-07-14");
        hike2 = new ToDoHike("Mount Seymour", "Vancouver", 9.0, "2025-08-16");
        hikesW.addHike(hike1);
        hikesW.addHike(hike2);
    }

    @Test
    void hikeCompletedTest() {

        CompletedHike c = hikesW.hikeCompleted(1);
        CompletedHike c1 = new CompletedHike("Central Park", 0.0, 3.0, "", 0);

        assertEquals(c1.getName(), c.getName());
        assertEquals(c1.getTime(), c.getTime());
        assertEquals(c1.getLength(), c.getLength());
        assertEquals(c1.getDate(), c.getDate());
        assertEquals(c1.getRating(), c.getRating());
    }

    @Test
    void addHikeTest() {
        hikesW.addHike(hike1);
        assertTrue(hike1 == hikesW.getHike(1));
    }

    @Test 
    void getHikeTest() {
        assertEquals(hike1, hikesW.getHike(hike1.getId()));
        assertEquals(hike2, hikesW.getHike(hike2.getId()));

    }

    @Test
    void getHikeNames() {
        List<String> namesTest = new ArrayList<>();
        namesTest.add("1. Central Park");
        namesTest.add("2. Mount Seymour"); 
        assertEquals(namesTest, hikesW.getHikeNames());
    }



}
