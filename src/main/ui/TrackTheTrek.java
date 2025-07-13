package ui;

import java.util.Scanner;

import model.ToDoHike;
import model.Wishlist;
import model.CompletedHike;
import model.HikesDone;

public class TrackTheTrek {

    private Scanner input;
    private Wishlist hikesW;
    private HikesDone hikesC;
    private ToDoHike hikeToDo;

    // runs Hiking application
    public TrackTheTrek() {
        input = new Scanner(System.in);
        hikesW = new Wishlist();
        hikesC = new HikesDone();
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
        System.out.println("1 - Add a hike to wishlist"
                + "\n2 - View wishlist"
                + "\n3 - View completed hikes"
                + "\n4 - View details of a completed hike"
                + "\n5 - View details of a wishlist hike"
                + "\n6 - Compare two completed hikes"
                + "\n7 - Exit");
    }

    // MODIFIES: this
    // EFFECTS: processes user commands
    private void processCommand(String command) {
        if (command.equals("1")) {
            addHike();
        } else if (command.equals("2")) {
            viewWishlist();
        } else if (command.equals("3")) {
            viewCompletedList();
        } else if (command.equals("4")) {
            System.out.print("Enter hike you've done before to view it's details: ");
            String name = input.nextLine();
            viewCompletedHike(name);
        } else if (command.equals("5")) {
            System.out.print("After viewing wishlist, input the number of the desired hike for its details: ");
            int id = input.nextInt();
            input.nextLine();
            viewToDoHike(id);
        } else if (command.equals("6")) {
            input.nextLine();
            System.out.print("Enter first hike name: ");
            String name1 = input.nextLine();
            System.out.print("Enter second hike name: ");
            String name2 = input.nextLine();
            compareHikes(name1, name2);
        }
    }

    // MODIFIES: this
    // EFFECTS: adds hike from user input to wishlist
    private void addHike() {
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
    //          if wishlist is empty = "You have no hikes in your wishlist"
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
    //          if list is empty = "You have completed 0 hikes!"
    private void viewCompletedList() {
        if (hikesC.totalAvgPace() == 0.0) {
            input.nextLine();

            System.out.println("You have completed 0 hikes! Do you want to add one? (y or n)");
            String y = input.nextLine();

            if (y.equalsIgnoreCase("y")) {
                createHike();
            }

        } else {
            System.out.println("COMING SOON: already finished 4 other user stories");
            input.nextLine();
            createHike();
        }
    }

    // MODIFIES: this
    // EFFECTS: creates a hike that has been hiked before
    private void createHike() {
        System.out.println("What is the name of the hike you would like to add?");
        String name = input.nextLine();

        System.out.println("How long did it take?");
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
        CompletedHike hikeC = hikesC.getHikeName(name);

        if (hikeC != null) {
            System.out.println("Here are the details of your completed hike: ");
            System.out.println(hikeC);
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
    //          comparison
    private void compareHikes(String name1, String name2) {
        CompletedHike hike1 = hikesC.getHikeName(name1);
        CompletedHike hike2 = hikesC.getHikeName(name2);

        if (hike1 == null || hike2 == null) {
            System.out.println("One or both hikes not found!");
            return;
        } else {
            System.out.println(hike1.compareTwoHikes(hike2));
        }
    }

}