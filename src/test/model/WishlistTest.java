package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
        ToDoHike.resetNextId();
        hikesW = new Wishlist("My hike wishes");
        hike1 = new ToDoHike("Central Park", "Burnaby", 3.0, "2025-07-14");
        hike2 = new ToDoHike("Mount Seymour", "Vancouver", 9.0, "2025-08-16");

    }

    @Test
    void getIndexExactMatchTest() {
        hikesW.addHike(hike1);
        assertEquals(hike1.getId(), hikesW.getIndex("2025-07-14", "Central Park"));
    }

    @Test
    void getIndexOnlyDateMatchTest() {
        hikesW.addHike(hike1);
        assertEquals(0, hikesW.getIndex("2025-07-14", "WrongName Test"));
    }

    @Test
    void getIndexNoMatchTest() {
        hikesW.addHike(hike1);
        assertEquals(0, hikesW.getIndex("2024-01-01", "Central Park"));
    }

    @Test
    void getHikeNames() {
        hikesW.addHike(hike1);
        hikesW.addHike(hike2);
        List<String> namesTest = new ArrayList<>();
        namesTest.add("1. Central Park");
        namesTest.add("2. Mount Seymour");
        assertEquals(namesTest, hikesW.getHikeNames());
    }

    @Test
    void getHikesTest() {
        hikesW.addHike(hike1);
        hikesW.addHike(hike2);
        List<ToDoHike> result = hikesW.getHikes();
        assertEquals(2, result.size());
        assertEquals(hike1, result.get(0));
        assertEquals(hike2, result.get(1));
    }

    @Test
    void hikeCompletedTest() {
        hikesW.addHike(hike1);
        hikesW.addHike(hike2);
        CompletedHike c = hikesW.hikeCompleted(1);

        assertEquals("Central Park", c.getName());
        assertEquals(0.0, c.getTime());
        assertEquals(3.0, c.getLength());
        assertEquals("", c.getDate());
        assertEquals(0, c.getRating());
    }

    @Test
    void hikeCompletedInvalidTest() {
        hikesW.addHike(hike1);
        hikesW.addHike(hike2);

        CompletedHike c = hikesW.hikeCompleted(100);

        assertEquals(null, c);
    }

    @Test
    void addHikeTest() {
        hikesW.addHike(hike1);
        assertEquals(hike1, hikesW.getHike(1));
    }

    @Test
    void getHikeTest() {
        hikesW.addHike(hike1);
        hikesW.addHike(hike2);
        assertEquals(hike1, hikesW.getHike(hike1.getId()));
        assertEquals(hike2, hikesW.getHike(hike2.getId()));

    }

    @Test
    void getHikeInvalidTest() {
        assertEquals(null, hikesW.getHike(hike1.getId()));
        assertEquals(null, hikesW.getHike(hike2.getId()));
    }

    @Test
    void getHikeWrongIdTest() {
        hikesW.addHike(hike1);
        assertEquals(null, hikesW.getHike(hike2.getId()));
    }

}
