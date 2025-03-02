package ui;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;

import java.util.Scanner;


// Represents the console user interface for the my lululemon jacket closet application
// Provided functionality to add, view, mark as available, mark as unavailable, and remove a lululemon jacket within the closet 
public class MyLululemonJacketClosetConsoleApp {
    private MyLululemonJacketCloset myLululemonJacketCloset;
    private Scanner scanner;
    private boolean isProgramRunning;
    private int lululemonJacketNumber;

    /*
     * EFFECTS: constructs an instance of the MyLululemonJacketClosetApp (console ui application) with an empty closet
     *          and initializes scanner
     */
    public MyLululemonJacketClosetConsoleApp() {
        // stub
    }

    /*
     * EFFECTS: starts the application and displays the main menu 
     */
    public void start() {
        // stub
    }

    /*
     * EFFECTS: displays the main menu options to the user by printing the menu options to the console
     */
    private void displayMainMenu() {
        // stub
    }

    /*
     * REQUIRES: user input for color, fabric, length of the Lululemon Jacket
     * MODIFIES: myLululemonJacketCloset
     * EFFECTS: creates a new Lululemon Jacket with the given inputs 
     *          adds the jacket to myLululemonJacketCloset
     *          prints confirmation message after the addition 
     */
    private void addLululemonJacket() {
       // stub
    }

    /*
     * EFFECTS: if myLululemonJacketCloset is empty, prints "The closet is empty!"
     *          otherwise, prints all Lululemon Jackets with their numbers,
     *          availability status, and descriptions
     */
    private void viewLululemonJackets() { 
        // stub
        }

        /*
         * REQUIRES: myLululemonJacketCloset is not empty
         *           valid Lululemon Jacket number from user input 
         * MODIFIES: chosen Lululemon Jacket in myLululemonJacketCloset
         * EFFECTS: if valid Lululemon Jacket number is entered by user, 
         *          marks the selected Lululemon Jacket as available to wear 
         *          and prints confirmation message that marking was successful
         *          if invalid input, prints error message asking for valid input entry
         */
        private void markAsAvailableToWear() {
            // stub
        }

        /*
         * REQUIRES: myLululemonJacketCloset is not empty
         *           valid Lululemon Jacket number from user input 
         * MODIFIES: chosen Lululemon Jacket in myLululemonJacketCloset
         * EFFECTS: if valid Lululemon Jacket number is entered by user, 
         *          marks the selected Lululemon Jacket as unavailable to wear 
         *          and prints confirmation message that marking was successful
         *          if invalid input, prints error message asking for valid input entry
         */
        private void markAsUnavailableToWear() {
            // stub
        }

        /*
         * REQUIRES: myLululemonJacketCloset is not empty
         *           valid Lululemon Jacket number from user input 
         * MODIFIES: myLululemonJacketCloset
         * EFFECTS: if valid Lululemon Jacket number is entered by user, 
         *          removes the selected Lululemon Jacket from myLululemonJacketCloset 
         *          and prints confirmation message that removal was successful
         *          if invalid input, prints error message asking for valid input entry
         */
        private void removeLululemonJacket() {
            viewLululemonJackets();;
            // stub

        }


}
