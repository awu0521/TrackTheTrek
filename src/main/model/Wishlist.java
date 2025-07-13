package model; 

import java.util.ArrayList;
import java.util.List;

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

    // MODIFIES: this
    // EFFECTS: gets and returns all hike names in wishlist so user can view it
    public List<String> getHikeNames() {
        List<String> names = new ArrayList<>();
        // add a for loop where it gets all the names in Wishlist and transferred into name List with assigned Id.
        return names; 
    }

    // MODIFIES: this
    // EFFECTS: returns the hike with the given id and removes it from the list;
    //          returns null if no such hike exists
    public ToDoHike getHikeById(int id) {
        return null; //stub
    }

    // EFFECTS: view hikes
    public List<ToDoHike> viewHikes() {
        return hikesW; //stub
    }





}