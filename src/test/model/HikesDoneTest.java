package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class HikesDoneTest {

    private HikesDone hikesD;
    private CompletedHike hike1;
    private CompletedHike hike2;

    @BeforeEach
    void setup() {
        CompletedHike.resetNextId();
        hikesD = new HikesDone("My completed hikes");
        hike1 = new CompletedHike("Grouse Grind", 1.0, 2.5, "2025-07-01", 4);
        hike2 = new CompletedHike("Stawamus Chief Peak 1", 2.0, 4.0, "2025-06-28", 3);
    }

    @Test
    void testGetHikeSize() {
        hikesD.addHike(hike1);
        assertEquals(1, hikesD.getSize());
        hikesD.addHike(hike2);
        assertEquals(2, hikesD.getSize());
    }

    @Test
    void getHikeEmptyTest() {
        assertEquals(null, hikesD.getHike(hike1.getName()));
        assertEquals(null, hikesD.getHike(hike2.getName()));
    }

    @Test
    void getHikeTest() {
        hikesD.addHike(hike1);
        hikesD.addHike(hike2);
        assertEquals(hike1, hikesD.getHike(hike1.getName()));
        assertEquals(hike2, hikesD.getHike(hike2.getName()));
    }

    @Test
    void getHikeInvalidIdTest() {
        hikesD.addHike(hike1);
        assertEquals(null, hikesD.getHike("Wrong Name"));
    }

    @Test
    void getHikeNameTest() {
        hikesD.addHike(hike1);
        assertEquals(hike1, hikesD.getHike("Grouse Grind"));
    }

    @Test
    void getHikeByIdTest() {
        hikesD.addHike(hike1);
        hikesD.addHike(hike2);
        assertEquals(hike1, hikesD.getHike(hike1.getId()));
        assertEquals(hike2, hikesD.getHike(hike2.getId()));
    }

    @Test
    void getHikeByInvalidIdTest() {
        hikesD.addHike(hike1);
        assertEquals(null, hikesD.getHike(999)); // ID that doesn't exist
    }

    @Test
    void getIndexValidTest() {
        hikesD.addHike(hike1);
        assertEquals(hike1.getId(), hikesD.getIndex(hike1.getDate(), hike1.getName()));
    }

    @Test
    void getIndexInvalidTest() {
        hikesD.addHike(hike1);
        assertEquals(0, hikesD.getIndex("2025-01-01", "NotRealHike"));
    }

    @Test
    void getIndexDateMatchOnlyTest() {
        hikesD.addHike(hike1);
        int index = hikesD.getIndex("2025-07-01", "WrongNameTest");
        assertEquals(0, index); 
    }

    @Test
    void getNameTest() {
        assertEquals("My completed hikes", hikesD.getName());
    }

    @Test
    void findHikeByNameInEmptyListInvalidTest() {
        assertEquals(false, hikesD.findHikeByName("Grouse Grind"));
    }

    @Test
    void findHikeByNameInListofOneValidTest() {
        hikesD.addHike(hike1);
        assertEquals(true, hikesD.findHikeByName("Grouse Grind"));
    }

    @Test
    void findHikeByNameInListofMultipleValidTest() {
        hikesD.addHike(hike1);
        hikesD.addHike(hike2);
        assertEquals(true, hikesD.findHikeByName("Grouse Grind"));
    }

    @Test
    void findHikeByNameInListofMultipleInValidTest() {
        hikesD.addHike(hike1);
        hikesD.addHike(hike2);
        assertEquals(false, hikesD.findHikeByName("G Grind"));
    }

    @Test
    void getHikeWrongNameTest() {
        hikesD.addHike(hike1);
        assertEquals(null, hikesD.getHike("Wrong Name"));
    }

    @Test
    void getHikeNamesTest() {
        hikesD.addHike(hike1);
        hikesD.addHike(hike2);
        var names = hikesD.getHikeNames();
        assertEquals(2, names.size());
        assertEquals(hike1.getId() + ". " + hike1.getName(), names.get(0));
        assertEquals(hike2.getId() + ". " + hike2.getName(), names.get(1));
    }

    @Test
    void getHikeNamesEmptyTest() {
        assertTrue(hikesD.getHikeNames().isEmpty());
    }

    @Test
    void addHikeTest() {
        hikesD.addHike(hike1);
        assertTrue(isAdded());
    }

    boolean isAdded() {
        CompletedHike getHikeAgain = hikesD.getHike(hike1.getName());
        if (hike1 == getHikeAgain) {
            return true;
        } else {
            return false;
        }
    }

    @Test
    void addHikeInvalidTest() {
        assertFalse(isAdded());
    }

    @Test
    void totalAvgPaceTest() {
        hikesD.addHike(hike1);
        hikesD.addHike(hike2);
        double expectedAvg = ((hike1.avgPace() + hike2.avgPace()) / 2);
        assertEquals(expectedAvg, hikesD.totalAvgPace());
    }

    @Test
    void totalAvgPaceEmptyTest() {
        assertEquals(0.0, hikesD.totalAvgPace());
    }

}
