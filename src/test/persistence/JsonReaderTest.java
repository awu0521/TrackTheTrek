package persistence;

import model.Wishlist;
import model.HikesDone;
import model.ToDoHike;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentWishlistFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Wishlist w = reader.readW();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderNonExistentHikesDoneFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            HikesDone d;
            d = reader.readD();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyWishlist() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyWishlist.json");
        try {
            Wishlist w = reader.readW();
            assertEquals(0, w.getSize());
            assertEquals("My Hiking Wishlist", w.getName());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderEmptyHikesDone() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyHikesDone.json");
        try {
            HikesDone d = reader.readD();
            assertEquals("My Completed Hikes", d.getName());
            assertEquals(0, d.getSize());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralWishlist() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralWishlist.json");
        try {
            Wishlist w = reader.readW();
            assertEquals("My Hiking Wishlist", w.getName());
            List<String> hikes = w.getHikeNames(); 
            assertEquals(2, hikes.size());
            ToDoHike h1 = new ToDoHike("Grouse", "Vancouver", 1.5, "07/21/2025");
            ToDoHike h2 = new ToDoHike("Seymour", "Vancouver", 1.7, "07/27/2025");
            checkToDoHike("Grouse", "Vancouver", 1.5, "07/21/2025", h1);
            checkToDoHike("Seymour", "Vancouver", 1.7, "07/27/2025", h2);
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralHikesDone() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralHikesDone.json");
        try {
            HikesDone d = reader.readD();
            assertEquals("My Completed Hikes", d.getName());
            List<String> hikes = d.getHikeNames(); 
            assertEquals(2, hikes.size());
            checkCompletedHike("Grouse", 1.0, 1.5, "07/01/2025", 5, d.getHike("Grouse"));
            checkCompletedHike("Seymour", 2.0, 3.0, "06/20/2025", 3, d.getHike("Seymour"));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}

