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
        hikesD = new HikesDone();
        hike1 = new CompletedHike("Grouse Grind", 1.0, 2.5, "2025-07-01", 4);
        hike2 = new CompletedHike("Stawamus Chief Peak 1", 2.0, 4.0, "2025-06-28", 3);
    }

     @Test
    void getHikeEmptyTest() {
        assertEquals(null, hikesD.getHike(hike1.getId()));
        assertEquals(null, hikesD.getHike(hike2.getId()));
    }

    @Test
    void getHikeTest() {
        hikesD.addHike(hike1); 
        hikesD.addHike(hike2); 
        assertEquals(hike1, hikesD.getHike(hike1.getId()));
        assertEquals(hike2, hikesD.getHike(hike2.getId()));
    }

    @Test
    void getHikeInvalidIdTest() {
        hikesD.addHike(hike1);
        assertEquals(null, hikesD.getHike(50));
    }

    @Test
    void getHikeNameTest() {
        hikesD.addHike(hike1);
        assertEquals(hike1, hikesD.getHikeName("Grouse Grind"));
    }

    @Test
    void getHikeNameInvalidTest() {
        assertEquals(null, hikesD.getHikeName("Grouse Grind"));
    }

    @Test
    void getHikeWrongNameTest() {
        hikesD.addHike(hike1);
        assertEquals(null, hikesD.getHikeName("Wrong Name"));
    }

    @Test 
    void addHikeTest() {
        hikesD.addHike(hike1); 
        assertTrue(isAdded());
    }

    boolean isAdded() {
        CompletedHike getHikeAgain = hikesD.getHike(hike1.getId());
        if (hike1 == getHikeAgain){
            return true;
        }else {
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
        double expectedAvg = ((hike1.avgPace() + hike2.avgPace())/2);
        assertEquals(expectedAvg, hikesD.totalAvgPace());
    }

    @Test
    void totalAvgPaceEmptyTest() {
        assertEquals(0.0, hikesD.totalAvgPace());
    }


}
