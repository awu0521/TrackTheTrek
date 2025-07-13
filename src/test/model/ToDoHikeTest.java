package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

 public class ToDoHikeTest {

    ToDoHike hike1;

    @BeforeEach
    void setup() {
        ToDoHike.resetNextId();
        hike1 = new ToDoHike("Grouse Grind", "Vancouver", 2.5, "2025-09-30");
    }

    @Test
    void getterTest() {
        int id = hike1.getId();
        String name = hike1.getName();
        String location = hike1.getLocation();
        double length = hike1.getLength();
        String date = hike1.getDate();
        assertEquals(1, id);
        assertTrue(name.contains("Grouse Grind"));
        assertTrue(location.contains("Vancouver"));
        assertEquals(2.5, length);
        assertTrue(date.contains("2025-09-30"));

    }

    @Test
    void toStringTest() {
        String output = hike1.toString();
        assertTrue(output.contains("Hike: Grouse Grind"));
        assertTrue(output.contains("Location: Vancouver"));
        assertTrue(output.contains("Length: 2.5 km"));
        assertTrue(output.contains("Date set to hike: 2025-09-30"));
    }


}