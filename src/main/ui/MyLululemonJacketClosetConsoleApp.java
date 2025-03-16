
package ui;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import exceptions.EmptyException;

// Represents the console user interface for the my lululemon jacket closet application
// Provided functionality to add, view, mark as available, mark as unavailable, 
// and remove a lululemon jacket within the closet 
// JSON implementation code structure credit from: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public class MyLululemonJacketClosetConsoleApp {
    private static final String JSON_STORE = "./data/mylululemonjacketcloset.json";
    private MyLululemonJacketCloset myLululemonJacketCloset;
    private Scanner scanner;
    private int jacketNumber;
    private LululemonJacket lululemonJacket;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    /*
     * EFFECTS: constructs an instance of the MyLululemonJacketClosetApp (console ui
     * application) with an empty closet
     * and initializes scanner
     */
    public MyLululemonJacketClosetConsoleApp() throws FileNotFoundException {
        myLululemonJacketCloset = new MyLululemonJacketCloset("My Lululemon Jacket Closet");
        scanner = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    /*
     * EFFECTS: starts the application,
     * displays the main menu,
     * processes user's input in main menu
     */
    public void start() {
        boolean isProgramRunning = true;
        while (isProgramRunning) {
            displayMainMenu();
            String choice = scanner.nextLine();
            isProgramRunning = handleUserChoice(choice);
        }
        System.out.println("\nHave a lovely, blessed day :)\n");
    }

    /*
     * EFFECTS: processes user input (user choices)
     */
    private boolean handleUserChoice(String choice) {
        if (choice.equals("1")) {
            addLululemonJacket();
        } else if (choice.equals("2")) {
            viewLululemonJackets();
        } else if (choice.equals("3")) {
            markAsAvailableToWear();
        } else if (choice.equals("4")) {
            markAsUnavailableToWear();
        } else if (choice.equals("5")) {
            removeLululemonJacket();
        } else if (choice.equals("6")) {
            saveMyLululemonJacketClosetApp();
        } else if (choice.equals("7")) {
            loadMyLululemonJacketCloset();
        } else if (choice.equals("8")) {
            return false;
        } else {
            System.out.println("Not a valid entry. Please try again.");
        }
        return true;
    }

    /*
     * EFFECTS: displays a list of commands that can be used in the main menu
     */
    private void displayMainMenu() {
        System.out.println();
        System.out.println("Please select from one of the following options: ");
        System.out.println();
        System.out.println("1. Add new a Lululemon Jacket to my closet");
        System.out.println("2. View all my Lululemon Jackets");
        System.out.println("3. Mark my Lululemon Jacket as available to wear (*clean*)");
        System.out.println("4. Mark my Lululemon Jacket as unavailable to wear (*laundry*)");
        System.out.println("5. Remove a Lululemon Jacket from my closet");
        System.out.println("6. Save My Lululemon Jacket Closet to file");
        System.out.println("7. Load My Lululemon Jacket Closet from file");
        System.out.println("8. Exit Application");
        System.out.println();
    }

    /*
     * REQUIRES: user input for color(must not be empty) of the Lululemon Jacket
     * MODIFIES: myLululemonJacketCloset
     * EFFECTS: if at minimum the jacket color is entered by user input
     * creates a new Lululemon Jacket with the given inputs
     * adds the jacket to myLululemonJacketCloset
     * prints confirmation message after the addition
     * otherwise, if jacket color is not entered, prints error message
     */
    private void addLululemonJacket() {
        System.out.println("Enter the Lululemon Jacket's Color");
        String color = scanner.nextLine();

        if (color.isEmpty()) {
            System.out.println("You must input the Color to add jacket to closet! Please try again.");
            return;
        }

        System.out.println("Enter the Lululemon Jacket's Fabric");
        String fabric = scanner.nextLine();

        System.out.println("Enter the Lululemon Jacket's Length");
        String length = scanner.nextLine();
        System.out.println();

        LululemonJacket lululemonJacket = new LululemonJacket(color, fabric, length);
        myLululemonJacketCloset.addLululemonJacket(lululemonJacket);
        System.out.println("Lululemon Jacket added :)!");
    }

    /*
     * EFFECTS: if myLululemonJacketCloset is empty, prints "The closet is empty!"
     * otherwise, prints all Lululemon Jackets with their numbers,
     * availability status, and descriptions
     */
    private void viewLululemonJackets() {
        try {
            myLululemonJacketCloset.viewLululemonJackets();

            System.out.println("Your Lululemon Jackets: ");
            System.out.println();
            for (int i = 0; i < myLululemonJacketCloset.viewLululemonJackets().size(); i++) {
                LululemonJacket lululemonJacket = myLululemonJacketCloset.viewLululemonJackets().get(i);
                String status;
                if (lululemonJacket.getAvailabilityStatus()) {
                    status = "Available To Wear |";
                } else {
                    status = "Unavailable To Wear |";
                }
                System.out.println((i + 1) + ". " + status + " Color: " + lululemonJacket.getColor()
                        + " | Fabric: " + lululemonJacket.getFabric() + " | Length: " + lululemonJacket.getLength());
            }
        } catch (EmptyException e) {
            System.out.println("The closet is empty!");
        }
    }

    // EFFECTS: saves the my lululemon jacket closet app's state to file
    private void saveMyLululemonJacketClosetApp() {
        try {
            jsonWriter.open();
            jsonWriter.write(myLululemonJacketCloset);
            jsonWriter.close();
            System.out.println("Saved " + myLululemonJacketCloset.getName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads my lululemon jacket closet from file
    private void loadMyLululemonJacketCloset() {
        try {
            myLululemonJacketCloset = jsonReader.read();
            System.out.println("Loaded " + myLululemonJacketCloset.getName() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    /*
     * REQUIRES: myLululemonJacketCloset is not empty
     * valid Lululemon Jacket number from user input
     * EFFECTS: if valid Lululemon Jacket number is entered by user,
     * returns the selected jacket
     * otherwise, returns null if input is invalid
     */
    private LululemonJacket getSelectedJacket(String promptMessage) {
        try {
            viewLululemonJackets();

            System.out.println(promptMessage);
            this.jacketNumber = Integer.parseInt(scanner.nextLine()) - 1;
            if (jacketNumber >= 0 && jacketNumber < myLululemonJacketCloset.viewLululemonJackets().size()) {
                return myLululemonJacketCloset.viewLululemonJackets().get(jacketNumber);
            } else {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            System.out.println("Not a valid entry. Please enter a valid Jacket number.");
            return null;
        } catch (EmptyException e) {
            System.out.println("The closet is empty!");
            return null;
        }
    }

    /*
     * MODIFIES: chosen Lululemon Jacket in myLululemonJacketCloset
     * EFFECTS: if Lululemon Jacket is not null,
     * marks the selected Lululemon Jacket as available to wear
     * and prints confirmation message that marking was successful
     * otherwise, does nothing
     */
    private void markAsAvailableToWear() {
        this.lululemonJacket = getSelectedJacket("\n Please enter the number of the jacket"
                + " to mark as available to wear: ");
        if (lululemonJacket != null) {
            lululemonJacket.setAvailabilityStatus(true);
            System.out.println("Jacket is marked as available to wear!");
        }
    }
    /*
     * MODIFIES: chosen Lululemon Jacket in myLululemonJacketCloset
     * EFFECTS: if Lululemon Jacket is not null,
     * marks the selected Lululemon Jacket as unavailable to wear
     * and prints confirmation message that marking was successful
     * otherwise, does nothing
     */

    private void markAsUnavailableToWear() {
        this.lululemonJacket = getSelectedJacket("\n Please enter the number of the jacket"
                + " to mark as unavailable to wear: ");
        if (lululemonJacket != null) {
            lululemonJacket.setAvailabilityStatus(false);
            System.out.println("Jacket is marked as unavailable to wear!");
        }
    }

    /*
     * MODIFIES: myLululemonJacketCloset
     * EFFECTS: if Lululemon Jacket is not null,
     * removes the selected Lululemon Jacket from myLululemonJacketCloset
     * and prints confirmation message that removal was successful
     * otherwise, does nothing
     */
    private void removeLululemonJacket() {
        this.lululemonJacket = getSelectedJacket("\n Please enter the number of the jacket to remove from closet: ");
        if (lululemonJacket != null) {
            myLululemonJacketCloset.removeLululemonJacket(lululemonJacket);
            System.out.println("Jacket is removed from closet!");
        }
    }

}
