package model;

import org.json.JSONObject;

import persistence.Writable;

/* Represents a wishlist hiking trail having a hike name, rating, trail length, location name and a future date */
public class ToDoHike implements Writable {

    private static int nextHikeId = 1; // tracks hike so user can refer back to it if they wish
    private int id; // hike id
    private String name; // name of hike
    private String location; // location name of hike
    private double length; // hike length in km
    private String date; // date of when user would like to hike

    /*
     * REQUIRES: hikeName to have > 0 in string length, dateSet having a future date
     * EFFECTS: hike id is a positive integer not assigned to any other hike;
     * name is set to hikeName; location is set to locationName;
     * length is set to hikeLength; date is set to dateSet.
     */
    public ToDoHike(String hikeName, String locationName, double hikeLength, String dateSet) {
        EventLog.getInstance().logEvent(new Event("Made a wishlist hike named: " + hikeName));
        this.id = nextHikeId; // assigns hike id
        nextHikeId++; // next hike that user adds will be updated
        this.name = hikeName;
        location = locationName;
        length = hikeLength;
        date = dateSet;
    }

    public static void resetNextId() {
        nextHikeId = 1;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public double getLength() {
        return length;
    }

    public String getDate() {
        return date;
    }

    /*
     * EFFECTS: prints the details of the future hike
     */
    @Override
    public String toString() {
        EventLog.getInstance().logEvent(new Event("Viewed a wishlist hike details for: " + this.name));

        return "Hike: " + name + "\n" + "Location: " + location
                + "\n" + "Length: " + length + " km" + "\n" + "Date set to hike: " + date;

    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("date", date);
        json.put("length", length);
        json.put("location", location);
        json.put("name", name);
        return json;
    }

}
