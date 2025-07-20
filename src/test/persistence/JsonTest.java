package persistence;

import model.CompletedHike;
import model.ToDoHike;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkToDoHike(String hikeName, String locationName, double hikeLength, String dateSet, ToDoHike d) {
        assertEquals(hikeName, d.getName());
        assertEquals(locationName, d.getLocation());
        assertEquals(hikeLength, d.getLength());
        assertEquals(dateSet, d.getDate());
    }

    protected void checkCompletedHike(String hikeName, double hikeTime, 
                                        double hikeLength, String dateHiked, int rateHike, CompletedHike c) {
        assertEquals(hikeName, c.getName());
        assertEquals(hikeTime, c.getTime());
        assertEquals(hikeLength, c.getLength());
        assertEquals(dateHiked, c.getDate());
        assertEquals(rateHike, c.getRating());
    }
}