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

    // EFFECTS: gets a hike by id, returns null if hike is not found in list
    public CompletedHike getHike(int id) {
        for (CompletedHike h: hikesD) {
            if (h.getId() == id) {
                return h;
            }
        }

        return null;
    }

    // EFFECTS: gets a hike by name, returns null if hike is not found in list
    public CompletedHike getHikeName(String name) {
        for (CompletedHike h: hikesD) {
            if (h.getName().equalsIgnoreCase(name)) {
                return getHike(h.getId());
            }
        }
        return null;
    }

    // MODIFIES: this
    // EFFECTS: inserts a completed hike into the list of hikes finished
    public void addHike(CompletedHike h) {
        hikesD.add(h);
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