package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

 class CompletedHikeTest {

    CompletedHike hike1;
    CompletedHike hike2;

    @BeforeEach
    void setup() {
        CompletedHike.resetNextId();
        hike1 = new CompletedHike("Grouse Grind", 1.0, 2.5, "2025-07-01", 4);
        hike2 = new CompletedHike("Stawamus Chief Peak 1", 2.0, 4.0, "2025-06-28", 3);
    }

    @Test
    void getterTest() {
        int id = hike1.getId();
        String name = hike1.getName();
        double time = hike1.getTime();
        double length = hike1.getLength();
        String date = hike1.getDate();
        int rating = hike1.getRating();
        assertEquals(1, id);
        assertTrue(name.contains("Grouse Grind"));
        assertEquals(1.0, time);
        assertEquals(2.5, length);
        assertTrue(date.contains("2025-07-01"));
        assertEquals(4, rating);

    }

    @Test
    void toStringTest() {
        String output = hike1.toString();
        assertTrue(output.contains("Completed hike name: Grouse Grind"));
        assertTrue(output.contains("Time it took to hike: 1.0"));
        assertTrue(output.contains("Length: 2.5"));
        assertTrue(output.contains("Date hiked: 2025-07-01"));
        assertTrue(output.contains("Rated: 4/5 stars!"));
    }

    @Test 
    void avgPaceTest() {
        double output = hike1.avgPace();
        assertEquals(2.5, output);
    }

    @Test
    void compareTwoHikesTest() {
        String output = hike1.compareTwoHikes(hike2);
        assertTrue(output.contains("Comparing Grouse Grind and Stawamus Chief Peak 1:"));
        assertTrue(output.contains("Distance of hike: 2.5 km | 4.0 km"));
        assertTrue(output.contains("Time it took to hike: 1.0 hr | 2.0 hr"));
        assertTrue(output.contains("Average pace: 2.5 km/hr | 2.0 km/hr"));
    }


}









     

    


