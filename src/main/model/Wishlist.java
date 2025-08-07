package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

/* Represents list of desired hikes */
public class Wishlist implements Writable {

    private List<ToDoHike> hikesW; // list of ToDoHike
    private String name;

    // EFFECTS: constructs wishlist with a name and empty list
    public Wishlist(String name) {

        hikesW = new ArrayList<>();
        this.name = name;

    }

    public int getIndex(String date, String name) {
        for (ToDoHike h : hikesW) {
            if (h.getDate().equals(date) && h.getName().equals(name)) {
                return h.getId();
            }
        }
        return 0;
    }

    // MODIFIES: this
    // EFFECTS: inserts a future hike into the list of hikes to complete
    public void addHike(ToDoHike h) {
        EventLog.getInstance().logEvent(new Event("The hike: " + h.getName() + " is added to wishlist."));
        hikesW.add(h);
    }

    // EFFECTS: gets size of list
    public int getSize() {
        return hikesW.size();
    }

    // EFFECTS: returns name of wishlist
    public String getName() {
        return this.name;
    }

    public List<ToDoHike> getHikes() {
        List<ToDoHike> hikes = new ArrayList<>();
        for (ToDoHike h : hikesW) {
            hikes.add(h);
        }

        return hikes;
    }

    // REQUIRES: non empty list
    // EFFECTS: gets the hike through id, returns null if not found
    public ToDoHike getHike(int id) {
        for (ToDoHike h : hikesW) {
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
        for (ToDoHike h : hikesW) {
            String nameWithId = h.getId() + ". " + h.getName();
            names.add(nameWithId);
        }

        return names;
    }

    // MODIFIES: this
    // EFFECTS: returns the hike with the given id and removes it from the list;
    // returns null if no such hike exists
    public CompletedHike hikeCompleted(int id) {
        for (ToDoHike h : hikesW) {
            if (id == h.getId()) {
                CompletedHike c = new CompletedHike(h.getName(), 0.0, h.getLength(), "", 0);
                return c;
            }
        }

        return null;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("Wishlist", toDoHikesToJson());
        return json;
    }

    // EFFECTS: returns things in this wishlist as a JSON array
    private JSONArray toDoHikesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (ToDoHike t : hikesW) {
            jsonArray.put(t.toJson());
        }

        return jsonArray;
    }

}