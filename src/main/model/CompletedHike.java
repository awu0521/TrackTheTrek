package model;

import org.json.JSONObject;

import persistence.Writable;

/* Represents a completed hike from wishlist or from user directly,
 * has a hike name, rating, trail length, location name, time it took to hike and rating scale out of 5.
 */

public class CompletedHike implements Writable {
    
    private static int nextHikeId = 1; // tracks hike so user can refer back to it if they wish 
    private int id; // hike id
    private String name; // name of hike
    private double time; // time it took to hike
    private double length; // hike length 
    private String date; // date of when user hiked
    private int rating; // rating of hike


    /*
     * REQUIRES: hikeName to have > 0 in string length, dateSet having a current or past date,
     *          0 <= rateHike <= 5. 
     * EFFECTS: hike id is a positive integer not assigned to any other hike;
     *          name is set to hikeName; time is set to hikeTime; 
     *          length is set to hikeLength; date is set to dateHiked, rating is set to rateHike
     */
    public CompletedHike(String hikeName, double hikeTime, double hikeLength, String dateHiked, int rateHike) {
        EventLog.getInstance().logEvent(new Event("Made a completed hike named: " + hikeName));
        this.id = nextHikeId; // assigns hike id
        nextHikeId++; // next hike that user adds will be updated
        this.name = hikeName;
        time = hikeTime;
        length = hikeLength; 
        date = dateHiked;
        rating = rateHike;

    }

    
    public int getId() {
        return id;
    }

    public String getName() {
        return name; 
    }

    public double getTime() {
        return time;
    }

    public double getLength() {
        return length;
    }

    public String getDate() {
        return date;
    }

    public int getRating() {
        return rating;
    }

    public static void resetNextId() {
        nextHikeId = 1;
    }

    /*
     * EFFECTS: prints the details of the hike
     */
    @Override
    public String toString() {
        String newline = System.lineSeparator();
        EventLog.getInstance().logEvent(new Event("Viewed a completed hike details for: " + this.name));

        return "Completed hike name: " + name + newline + "Time it took to hike: " + time 
            + newline + "Length: " + length + newline + "Date hiked: " + date + newline
            + "Rated: " + rating + "/5 stars!";

    }

    /*
    * REQUIRES: 
    * MODIFIES: 
    * EFFECTS: returns average pace of hike (length/ time) 
    */
    public double avgPace() {
        return (length / time);
    }

    /*
    * REQUIRES: two different names of hikes
    * EFFECTS: Compares two different hikes by returning avg pace, date hiked and names.
    */
    public String compareTwoHikes(CompletedHike other) {
        String compared = "Comparing " + name + " and " + other.name + ":" 
                + "\n Distance of hike: " + length + " km" + " | " + other.length + " km"
                + "\n Time it took to hike: " + time + " hr" + " | " + other.time + " hr"
                + "\n Average pace: " + avgPace() + " km/hr | " + other.avgPace() + " km/hr";
        return compared;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("rating", rating);
        json.put("date", date);
        json.put("time", time);
        json.put("length", length);
        json.put("time", time);
        json.put("name", name);
        
        
       
        
        
        return json;
    }

}
