package ui;

import model.ToDoHike;
import model.Wishlist;
import model.CompletedHike;
import model.HikesDone;

import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

/**
 * Manages interaction between the TrackTheTrek GUI and the model package.
 * Handles operations for adding, retrieving, and comparing hikes in both
 * the wishlist and completed hikes lists, as well as saving and loading
 * application state to and from JSON files.
 */

public class ManagerForGUI {

    private static final String JSON_W = "./data/wishlist.json";
    private static final String JSON_D = "./data/hikesDone.json";

    private Wishlist hikesW;
    private HikesDone hikesC;
    private JsonWriter jsonWriterW;
    private JsonReader jsonReaderW;
    private JsonWriter jsonWriterD;
    private JsonReader jsonReaderD;

    public ManagerForGUI() {

        hikesW = new Wishlist("My Hiking Wishlist");
        hikesC = new HikesDone("My Completed Hikes");
        jsonWriterW = new JsonWriter(JSON_W);
        jsonReaderW = new JsonReader(JSON_W);
        jsonWriterD = new JsonWriter(JSON_D);
        jsonReaderD = new JsonReader(JSON_D);
    }

    public void addWishlistHike(String name, String location, double length, String date) {
        ToDoHike hike = new ToDoHike(name, location, length, date);
        hikesW.addHike(hike);
    }

    public void addCompletedHike(String name, double time, double length, String date, int rating) {
        CompletedHike hike = new CompletedHike(name, time, length, date, rating);
        hikesC.addHike(hike);
    }

    public List<String> getWishlistNames() {
        return hikesW.getHikeNames();
    }

    public List<String> getCompletedNames() {
        return hikesC.getHikeNames();
    }

    public ToDoHike getToDoHike(int index) {
        return hikesW.getHike(index);
    }

    public int getIndexW(String date, String name) {
        return hikesW.getIndex(date, name);
    }

    public int getIndexC(String date, String name) {
        return hikesC.getIndex(date, name);
    }

    public CompletedHike getCompletedHike(String name) {
        return hikesC.getHike(name);
    }

    public String compareHikes(String name1, String name2) {
        CompletedHike h1 = hikesC.getHike(name1);
        CompletedHike h2 = hikesC.getHike(name2);
        if (h1 == null || h2 == null) {
            return "One or both hikes not found.";
        }

        return h1.compareTwoHikes(h2);
    }

    public void save() throws FileNotFoundException {
        jsonWriterW.open();
        jsonWriterW.writeW(hikesW);
        jsonWriterW.close();
        jsonWriterD.open();
        jsonWriterD.writeD(hikesC);
        jsonWriterD.close();
    }

    public void load() throws IOException {
        ToDoHike.resetNextId();
        CompletedHike.resetNextId();
        hikesW = jsonReaderW.readW();
        hikesC = jsonReaderD.readD();
    }
}
