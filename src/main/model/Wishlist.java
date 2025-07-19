package model; 

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

/* Represents list of desired hikes */
public class Wishlist {

    private List<ToDoHike> hikesW; //list of ToDoHike

    public Wishlist() {

        hikesW = new ArrayList<>();

    }

    // MODIFIES: this
    // EFFECTS: inserts a future hike into the list of hikes to complete
    public void addHike(ToDoHike h) {
        hikesW.add(h);
    }

    // REQUIRES: non empty list
    // EFFECTS: gets the hike through id, returns null if not found
    public ToDoHike getHike(int id) {
        for (ToDoHike h: hikesW) {
            if (h.getId() == id) {
                return h;
            }
        }

        return null;
    }

    // REQURIES: non empty list
    // MODIFIES: this
    // EFFECTS: gets and returns all hike names in wishlist so user can view it
    public List<String> getHikeNames() {
        List<String> names = new ArrayList<>();
        for (ToDoHike h: hikesW) {
            String nameWithId = h.getId() + ". " + h.getName();
            names.add(nameWithId);
        }      

        return names; 
    }

    // MODIFIES: this
    // EFFECTS: returns the hike with the given id and removes it from the list;
    //          returns null if no such hike exists
    public CompletedHike hikeCompleted(int id) {
        for (ToDoHike h: hikesW) {
            if (id == h.getId()) {
                CompletedHike c = new CompletedHike(h.getName(), 0.0, h.getLength(), "", 0);
                return c;
            }
        }

        return null; 
    }

}