package persistence;

import model.ToDoHike;
import model.CompletedHike;
import model.Wishlist;
import model.HikesDone;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {
   
    @Test
    void testWriterInvalidFileW() {
        try {
            Wishlist w = new Wishlist("My Hiking Wishlist");
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterInvalidFileD() {
        try {
            HikesDone d = new HikesDone("My Completed Hikes");
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyWishlist() {
        try {
            Wishlist w = new Wishlist("My Hiking Wishlist");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyWishlist.json");
            writer.open();
            writer.writeW(w);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyWishlist.json");
            w = reader.readW();
            assertEquals("My Hiking Wishlist", w.getName());
            assertEquals(0, w.getSize());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralWishlist() {
        try {
            Wishlist w = new Wishlist("My Hiking Wishlist");
            ToDoHike g = new ToDoHike("Grouse", "Vancouver", 1.5, "07/21/2025");
            ToDoHike s = new ToDoHike("Seymour", "Vancouver", 1.7, "07/27/2025");
            w.addHike(g);
            w.addHike(s);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralWishlist.json");
            writer.open();
            writer.writeW(w);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralWishlist.json");
            w = reader.readW();
            assertEquals("My Hiking Wishlist", w.getName());
            List<String> hikes = w.getHikeNames();
            assertEquals(2, hikes.size());
            checkToDoHike("Grouse", "Vancouver", 1.5, "07/21/2025", g);
            checkToDoHike("Seymour", "Vancouver", 1.7, "07/27/2025", s);

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

        @Test
    void testWriterEmptyHikesDone() {
        try {
            HikesDone d = new HikesDone("My Completed Hikes");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyHikesDone.json");
            writer.open();
            writer.writeD(d);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyHikesDone.json");
            d = reader.readD();
            assertEquals("My Completed Hikes", d.getName());
            assertEquals(0, d.getSize());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralHikesDone() {
        try {
            HikesDone d = new HikesDone("My Completed Hikes");
            d.addHike(new CompletedHike("Grouse", 1.0, 1.5, "07/01/2025", 5));
            d.addHike(new CompletedHike("Seymour", 2.0, 3.0, "06/20/2025", 3));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralHikesDone.json");
            writer.open();
            writer.writeD(d);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralHikesDone.json");
            d = reader.readD();
            assertEquals("My Completed Hikes", d.getName());
            List<String> hikes = d.getHikeNames();
            assertEquals(2, hikes.size());
            checkCompletedHike("Grouse", 1.0, 1.5, "07/01/2025", 5, d.getHike("Grouse"));
            checkCompletedHike("Seymour", 2.0, 3.0, "06/20/2025", 3, d.getHike("Seymour"));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}