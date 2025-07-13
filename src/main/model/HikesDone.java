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

    // EFFECTS: gets a hike by id 
    public CompletedHike getHike(int id) {
        return null; //stub
    }

    // MODIFIES: this
    // EFFECTS: inserts a completed hike into the list of hikes finished
    public void addHike(CompletedHike h) {
        hikesD.add(h);
    }


    //EFFECTS: adds all the average paces up from completed hikes, 0 if no hikes in list
    public double totalAvgPace() {
        return 0.0; //stub
    }
}