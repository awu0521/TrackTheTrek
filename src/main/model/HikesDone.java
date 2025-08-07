package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

/* 
 * Represents list of hikes completed 
 */

public class HikesDone implements Writable {

    private List<CompletedHike> hikesD;
    private String name;

    public HikesDone(String name) {

        hikesD = new ArrayList<>();
        this.name = name;

    }

    // EFFECTS: returns a hike by name, returns null if hike is not found in list
    public CompletedHike getHike(String name) {
        for (CompletedHike h : hikesD) {
            if (h.getName().equals(name)) {
                return h;
            }
        }

        return null;
    }

    // EFFECTS: returns a hike by index number, returns null if hike is not found in
    // list
    public CompletedHike getHike(int index) {
        for (CompletedHike h : hikesD) {
            if (h.getId() == (index)) {
                return h;
            }
        }

        return null;
    }

    public int getIndex(String date, String name) {
        for (CompletedHike h : hikesD) {
            if (h.getDate().equals(date) && h.getName().equals(name)) {
                return h.getId();
            }
        }
        return 0;
    }

    // EFFECTS: returns list name
    public String getName() {
        return this.name;
    }

    // EFFECTS: gets a hike by name, returns false if hike is not found in list
    // true if found
    public Boolean findHikeByName(String name) {
        for (CompletedHike h : hikesD) {
            if (h.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // MODIFIES: this
    // EFFECTS: inserts a completed hike into the list of hikes finished
    public void addHike(CompletedHike h) {
        EventLog.getInstance()
                .logEvent(new Event("The hike: " + h.getName() + " is added to completed list of hikes."));
        hikesD.add(h);
    }

    // EFFECTS: returns the size of hike list
    public int getSize() {
        return hikesD.size();
    }

    // EFFECTS: returns hike names in order of oldest -> latest added (numbered by
    // id).
    public List<String> getHikeNames() {
        List<String> hikeNames = new ArrayList<>();
        for (CompletedHike h : hikesD) {
            String result = h.getId() + ". " + h.getName();
            hikeNames.add(result);
        }

        return hikeNames;

    }

    // EFFECTS: adds all the average paces up from completed hikes / total size of
    // list,
    // returns 0.0 if no hikes in list
    public double totalAvgPace() {
        double total = 0.0;
        if (hikesD.isEmpty()) {
            return total;
        } else {
            for (CompletedHike h : hikesD) {
                total += h.avgPace();
            }
            EventLog.getInstance().logEvent(new Event("Computed total average pace of completed hikes."));
            return total / hikesD.size();
        }

    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("HikesDone", toDoHikesToJson());
        json.put("name", name);
        return json;
    }

    // EFFECTS: returns things in this hikesdone as a JSON array
    private JSONArray toDoHikesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (CompletedHike c : hikesD) {
            jsonArray.put(c.toJson());
        }

        return jsonArray;
    }
}