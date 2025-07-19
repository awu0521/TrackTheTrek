package model;

import java.util.ArrayList;
import java.util.List;

/* 
 * Represents list of hikes completed 
 */

public class HikesDone {

    private List<CompletedHike> hikesD;

    public HikesDone() {

        hikesD = new ArrayList<>();

    }

    // EFFECTS: returns a hike by name, returns null if hike is not found in list
    public CompletedHike getHike(String  name) {
        for (CompletedHike h: hikesD) {
            if (h.getName() == name) {
                return h;
            }
        }

        return null;
    }

    // EFFECTS: gets a hike by name, returns false if hike is not found in list
    //          true if found
    public Boolean findHikeByName(String name) {
        for (CompletedHike h: hikesD) {
            if (h.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // MODIFIES: this
    // EFFECTS: inserts a completed hike into the list of hikes finished
    public void addHike(CompletedHike h) {
        hikesD.add(h);
    }

    // EFFECTS: returns the size of hike list
    public int getHikeSize() {
        return hikesD.size();
    }

    // EFFECTS: returns hike names in order of oldest -> latest added (numbered by id).
    public List<String> getHikeNames() {
        List<String> hikeNames = new ArrayList<>();
        for (CompletedHike h: hikesD) {
            String result =  h.getId() + ". " + h.getName();
            hikeNames.add(result);
        }
        
        return hikeNames;

    }

    // EFFECTS: adds all the average paces up from completed hikes / total size of list, 
    //          returns 0.0 if no hikes in list
    public double totalAvgPace() {
        double total = 0.0;
        if (hikesD.isEmpty()) {
            return total;
        } else {
            for (CompletedHike h: hikesD) {
                total += h.avgPace();
            }
            return total / hikesD.size();
        }
    }
}