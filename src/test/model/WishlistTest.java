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
        CompletedHike cHike1 = new CompletedHike("Central Park", 1.0, 3.0, "2025-07-14", 3);
        CompletedHike cHike2 = new CompletedHike("Deer Lake", 1.0, 3.0, "2025-07-14", 3);  
        assertTrue(!(isNull(cHike2)));
        assertTrue(isNull(cHike1));
    }

    boolean isNull(CompletedHike c) {
        if (c == hikesW.hikeCompleted(1)) {
            return true;
        }else {
            return false;
        }
    }

    @Test
    void addHikeTest() {
        CompletedHike findHike = hikesW.hikeCompleted(hike1.getId()); 
        assertEquals(hike1, findHike);

    }

    @Test
    void getHikeNames() {
        List<String> namesTest = new ArrayList<>();
        namesTest.add("Central Park");
        namesTest.add("Mount Seymour"); 
        assertEquals(namesTest, hikesW.getHikeNames());
    }



}
