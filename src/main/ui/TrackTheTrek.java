package ui;

import java.util.Scanner;

public class TrackTheTrek {

    private Scanner input;

    // runs Tracking application
    public TrackTheTrek() {
        runApp();
    }

    // MODIFIES: this
    //EFFECTS: processes user input
    private void runApp() {
        displayMenu(); //stub
        addHike(); //stub
        viewWishlist(); //stub
        viewCompletedList(); //stub
        viewCompletedHike(); //stub
        viewToDoHike(); //stub
        compareHikes(null, null); //stub
    }

     // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println(""); //stub
    }
    

    // MODIFIES: this
    // EFFECTS: adds hike from user input to wishlist
    private void addHike() {
        System.out.println(""); //stub
    }

    // MODIFIES: this
    // EFFECTS: prints hike names on wishlist,
    //          if wishlist is empty = "You have no hikes in your wishlist"
    private void viewWishlist() {
        System.out.println(""); //stub
    }

    // MODIFIES: this
    // EFFECTS: prints all completed hike names,
    //          if list is empty = "You have completed 0 hikes!"
    private void viewCompletedList() {
        System.out.println(""); //stub
    }

    // MODIFIES: this
    // EFFECTS: prints selected hike details
    private void viewCompletedHike(){
        
    }

    // MODIFIES: this
    // EFFECTS: prints selected hike details
    private void viewToDoHike(){
        //stub
    }

    // REQUIRES: two different completed hike names from user
    // MODIFIES: this
    // EFFECTS: prints two completed different hikes that user inputted for comparison
    private void compareHikes(String name1, String name2){
        //stub
    }




}