package ui;

import java.util.Scanner;


import model.ToDoHike;
import model.Wishlist;
import model.CompletedHike;
import model.HikesDone;

import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;



public class TrackTheTrek {

    private static final String JSON_W = "./data/wishlist.json";
    private static final String JSON_D = "./data/hikesDone.json";

    private Scanner input;
    private Wishlist hikesW;
    private HikesDone hikesC;
    private ToDoHike hikeToDo;
    private JsonWriter jsonWriterW;
    private JsonReader jsonReaderW;
    private JsonWriter jsonWriterD;
    private JsonReader jsonReaderD;
    

    // runs Hiking application
    public TrackTheTrek() throws FileNotFoundException {
        input = new Scanner(System.in);
        hikesW = new Wishlist("My Hiking Wishlist");
        hikesC = new HikesDone("My Completed Hikes");
        jsonWriterW = new JsonWriter(JSON_W);
        jsonReaderW = new JsonReader(JSON_W);
        jsonWriterD = new JsonWriter(JSON_D);
        jsonReaderD = new JsonReader(JSON_D);
        runApp();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runApp() {
        boolean keepGoing = true;
        String command;

        while (keepGoing) {
            displayMenu();
            command = input.next();

            if (command.equals("7")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("\nSee you next time! \n-TrackTheTrek");
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("Display Menu: enter corresponding number for the action:");
        System.out.println("1 - Add a hike!"
                + "\n2 - View wishlist"
                + "\n3 - View completed hikes"
                + "\n4 - View details of a completed hike"
                + "\n5 - View details of a wishlist hike"
                + "\n6 - Compare two completed hikes"
                + "\ns -> Save to file"
                + "\nl -> Load from file"
                + "\n7 - Exit");
    }

    // MODIFIES: this
    // EFFECTS: processes user commands
    private void processCommand(String command) {
        if (command.equals("1")) {
            hikeType();
        } else if (command.equals("2")) {
            viewWishlist();
        } else if (command.equals("3")) {
            viewCompletedList();
        } else if (command.equals("4")) {
            step4();
        } else if (command.equals("5")) {
            step5();
        } else if (command.equals("6")) {
            step6();
        } else if (command.equals("s")) {
            save();
        } else if (command.equals("l")) {
            load();
        } else {
            System.out.println("Input invalid. Please choose a valid input!");
        }
    }

    // MODIFIES: this
    // EFFECTS: processes user inputs after the input "1" to see
    // if user wants to input a wishlist hike or a completed hike
    private void hikeType() {
        System.out.println("Have you completed this hike? (y/n)");
        input.nextLine();
        String answer = input.nextLine();
        if (answer.equals("y")) {
            addCompletedHike();
        } else if (answer.equals("n")) {
            addWishlistHike();
        } else {
            System.out.println("Invalid input. Please press y for yes, or n for no");
        }

    }

    // MODIFIES: this
    // EFFECTS: processes the user inputs after the input "4",
    // returns details of a finished hike based on hike id.
    private void step4() {
        input.nextLine();
        System.out.println("Enter hike you've done before to view it's details: ");
        String name = input.nextLine();
        viewCompletedHike(name);
    }

    // MODIFIES: this
    // EFFECTS: processes the user inputs after the input "5",
    // returns details of a unfinished hike based on hike id.
    private void step5() {
        viewWishlist();
        System.out.println("After viewing wishlist, input the number of the desired hike for its details: ");
        int id = input.nextInt();
        input.nextLine();
        viewToDoHike(id);
    }

    // MODIFIES: this
    // EFFECTS: processes the user inputs after the input "6",
    // returns the comparsion of two hikes based on user.
    private void step6() {
        System.out.println("Enter first hike name: ");
        String name1 = input.nextLine();
        System.out.println("Enter second hike name: ");
        String name2 = input.nextLine();
        compareHikes(name1, name2);

    }

    // MODIFIES: this
    // EFFECTS: adds hike from user input to wishlist
    private void addWishlistHike() {
        input.nextLine();
        System.out.println("What is the name of the hike you would like to add to wishlist?");
        String name = input.nextLine();

        System.out.println("Where is this hike?");
        String location = input.nextLine();

        System.out.println("What is the hike distance length in km?");
        double length = input.nextDouble();
        input.nextLine();

        System.out.println("When are you planning on going?");
        String date = input.nextLine();

        hikeToDo = new ToDoHike(name, location, length, date);
        hikesW.addHike(hikeToDo);

        System.out.println("Yay! You just added a hiking wish!");
    }

    // MODIFIES: this
    // EFFECTS: prints hike names on wishlist,
    // if wishlist is empty = "You have no hikes in your wishlist"
    private void viewWishlist() {
        if (hikesW.getHikeNames().isEmpty()) {
            System.out.println("You have no hikes in your wishlist!");
        } else {
            System.out.println("Let's view your desired hikes (by name)...");
            System.out.println(hikesW.getHikeNames());
        }

    }

    // MODIFIES: this
    // EFFECTS: prints all completed hike names,
    // if list is empty = "You have completed 0 hikes!"
    private void viewCompletedList() {
        input.nextLine();
        if (hikesC.getSize() == 0) {

            System.out.println("You have completed 0 hikes! Do you want to add one? (y or n)");
            String y = input.nextLine();

            if (y.equalsIgnoreCase("y")) {
                addCompletedHike();
            } else {
                System.out.println("There are no completed hikes to view!");
            }

        } else {
            System.out.println(hikesC.getHikeNames());
        }
    }

    // MODIFIES: this
    // EFFECTS: creates a hike that has been hiked before, adds the hike into a list
    // of completed hikes.
    private void addCompletedHike() {
        System.out.println("What is the name of the hike you would like to add?");
        String name = input.nextLine();

        System.out.println("How many hours did it take?");
        double time = input.nextDouble();

        System.out.println("What was the hike distance length in km?");
        double length = input.nextDouble();
        input.nextLine();

        System.out.println("When did you go?");
        String date = input.nextLine();

        System.out.println("Rate your experience out of 5:");
        int rating = input.nextInt();

        CompletedHike hikeC = new CompletedHike(name, time, length, date, rating);
        hikesC.addHike(hikeC);

        System.out.println("Yay! Your hike has been recorded.");
    }

    // MODIFIES: this
    // EFFECTS: prints selected hike details
    private void viewCompletedHike(String name) {
        System.out.println("Let's view a hike in detail...");
        CompletedHike completedHike = hikesC.getHike(name);

        if (hikesC.findHikeByName(name)) {
            System.out.println("Here are the details of your completed hike: ");
            System.out.println(completedHike);
        } else {
            System.out.println("No completed hike found with that name! ");
        }

    }

    // MODIFIES: this
    // EFFECTS: prints selected hike details
    private void viewToDoHike(int id) {
        System.out.println("Let's view a desired hike...");
        ToDoHike hikeToDo = hikesW.getHike(id);

        if (hikeToDo != null) {
            System.out.println("Here are the details of your desired hike: ");
            System.out.println(hikeToDo);
        } else {
            System.out.println("No completed hike found with that name! ");
        }

    }

    // REQUIRES: two different completed hike names from user
    // MODIFIES: this
    // EFFECTS: prints two completed different hikes that user inputted for
    // comparison
    private void compareHikes(String name1, String name2) {
        CompletedHike hike1 = hikesC.getHike(name1);
        CompletedHike hike2 = hikesC.getHike(name2);

        if (hike1 == null || hike2 == null) {
            System.out.println("One or both hikes not found!");
            return;
        } else {
            System.out.println(hike1.compareTwoHikes(hike2));
        }
    }

    
    // EFFECTS: saves the wishlist and hikesdone to file
    private void save() {
        try {
            jsonWriterW.open();
            jsonWriterW.writeW(hikesW);
            jsonWriterW.close();

            jsonWriterD.open();
            jsonWriterD.writeD(hikesC);
            jsonWriterD.close();

            System.out.println("Saved " + hikesW.getName() + " to " + JSON_W);
            System.out.println("Saved " + hikesC.getName() + " to " + JSON_D);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to files: " + JSON_W + "and" + JSON_D);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads wishlist and hikesdone from file
    private void load() {
        try {
            hikesW = jsonReaderW.readW();
            System.out.println("Loaded " + hikesW.getName() + " from " + JSON_W);
            hikesC = jsonReaderD.readD();
            System.out.println("Loaded " + hikesC.getName() + " from " + JSON_D);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_W + "and" + JSON_D);
        }
    }

}