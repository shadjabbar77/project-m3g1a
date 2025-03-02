
package ui;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;

import java.util.Scanner;


// Represents the console user interface for the my lululemon jacket closet application
// Provided functionality to add, view, mark as available, mark as unavailable, 
// and remove a lululemon jacket within the closet 
public class MyLululemonJacketClosetConsoleApp {
    private MyLululemonJacketCloset myLululemonJacketCloset;
    private Scanner scanner;
    private int jacketNumber;

    /*
     * EFFECTS: constructs an instance of the MyLululemonJacketClosetApp (console ui application) with an empty closet
     *          and initializes scanner
     */
    public MyLululemonJacketClosetConsoleApp() {
        myLululemonJacketCloset = new MyLululemonJacketCloset();
        scanner = new Scanner(System.in);
    }

    /*
     * EFFECTS: starts the application, 
     *          displays the main menu, 
     *          processes user's input in main menu
     */
    public void start() {
        boolean isProgramRunning = true;
        while (isProgramRunning) {
            displayMainMenu(); 
            String choice = scanner.nextLine();
            switch (choice) {
                case "1": addLululemonJacket(); 
                break;
                case "2": viewLululemonJackets(); 
                break;
                case "3": markAsAvailableToWear(); 
                break;
                case "4": markAsUnavailableToWear(); 
                break;
                case "5": removeLululemonJacket(); 
                break;
                case "6": isProgramRunning = false; 
                break;
                default: System.out.println("Not a valid entry. Please try again.");
            }
        }
        System.out.println();
        System.out.println("Have a lovely, blessed day :)");
        System.out.println();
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
        System.out.println("6. Exit Application");
        System.out.println();
    }

    /*
     * REQUIRES: user input for color(must not be empty), fabric, length of the Lululemon Jacket
     * MODIFIES: myLululemonJacketCloset
     * EFFECTS: if at minimum the jacket color is entered by user input 
     *          creates a new Lululemon Jacket with the given inputs 
     *          adds the jacket to myLululemonJacketCloset 
     *          prints confirmation message after the addition 
     *          otherwise, if jacket color is not entered, prints error message     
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
     *          otherwise, prints all Lululemon Jackets with their numbers,
     *          availability status, and descriptions
     */
    private void viewLululemonJackets() {
        if (myLululemonJacketCloset.viewLululemonJackets().isEmpty()) {
            System.out.println("The closet is empty!");
            return;
        }

        
        System.out.println("Your Lululemon Jackets: ");
        System.out.println();
        for (int i = 0; i < myLululemonJacketCloset.viewLululemonJackets().size(); i++) {
            LululemonJacket lululemonJacket = myLululemonJacketCloset.viewLululemonJackets().get(i);
            String status;
            if (lululemonJacket.getAvailabilityStatus()) {
                status = "Availible To Wear |";
            } else {
                status = "Unavailible To Wear |";
            }
            System.out.println((i + 1) + ". " + status + " Color: " + lululemonJacket.getColor() 
                    + " | Fabric: " + lululemonJacket.getFabric() + " | Length: " + lululemonJacket.getLength());
        }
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
        viewLululemonJackets();
        if (myLululemonJacketCloset.viewLululemonJackets().isEmpty()) {
            return;
        }
        System.out.println("Please enter the number of the Lululemon Jacket to mark as available to wear: ");
        try {
            this.jacketNumber = Integer.parseInt(scanner.nextLine()) - 1;
            if (jacketNumber >= 0 && jacketNumber < myLululemonJacketCloset.viewLululemonJackets().size()) {
                LululemonJacket lululemonJacket = myLululemonJacketCloset.viewLululemonJackets().get(jacketNumber);
                lululemonJacket.setAvailabilityStatus(true);
                System.out.println("Jacket is marked as available to wear!");
            } else {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            System.out.println("Not a valid entry. Please enter a valid Jacket number.");
        }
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
        viewLululemonJackets();
        if (myLululemonJacketCloset.viewLululemonJackets().isEmpty()) {
            return;
        }
        System.out.println("Please enter the number of the Lululemon Jacket to mark as unavailable to wear: ");
        try {
            this.jacketNumber = Integer.parseInt(scanner.nextLine()) - 1;
            if (jacketNumber >= 0 && jacketNumber < myLululemonJacketCloset.viewLululemonJackets().size()) {
                LululemonJacket lululemonJacket = myLululemonJacketCloset.viewLululemonJackets().get(jacketNumber);
                lululemonJacket.setAvailabilityStatus(false);
                System.out.println("Jacket is marked as unavailable to wear!");
            } else {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            System.out.println("Not a valid entry. Please enter a valid Jacket number.");
        }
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
        viewLululemonJackets();
        if (myLululemonJacketCloset.viewLululemonJackets().isEmpty()) {
            return;
        }
        System.out.println();
        System.out.println("Please enter the number of the Lululemon Jacket to remove from closet: ");
        try {
            this.jacketNumber = Integer.parseInt(scanner.nextLine()) - 1;
            if (jacketNumber >= 0 && jacketNumber < myLululemonJacketCloset.viewLululemonJackets().size()) {
                LululemonJacket lululemonJacket = myLululemonJacketCloset.viewLululemonJackets().get(jacketNumber);
                myLululemonJacketCloset.removeLululemonJacket(lululemonJacket);
                System.out.println("Jacket is removed from closet!");
            } else {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            System.out.println("Not a valid entry. Please enter a valid Jacket number.");
        }
    }


}
