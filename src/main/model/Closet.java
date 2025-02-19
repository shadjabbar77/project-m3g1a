package model;

import java.util.ArrayList; 

// Represents a closet which holds lululemon jackets
public class Closet {
    private ArrayList<LululemonJacket> lululemonJackets;

    /* 
     * EFFECTS: constructs an empty list of lululemon jackets
    */
    public Closet() {
        // stub
    }

    /*
     * MODIFIES: this.lululemonJackets (ArrayList<LululemonJacket>)
     * EFFECTS: adds the provided Lululemon Jacket to the closet
     */
    public void addLululemonJacket(LululemonJacket lululemonJacket) {
        // stub
    }

     /*
     * REQUIRES: this.lululemonJackets must be a non-empty list
     * EFFECTS: returns the list of Lululemon jackets in the closet
     */
    public ArrayList<LululemonJacket> viewLululemonJackets() {
        return null; // stub
    }

     /*
     * MODIFIES: this.lululemonJackets (ArrayList<LululemonJacket>)
     * EFFECTS: removes the provided Lululemon Jacket from the closet if it exists
     *          in the case of duplicates, removes one occurance
     */
    public void removeLululemonJacket(LululemonJacket lululemonJacket) {
        // stub
    }

    /*
     * EFFECTS: returns the number of lululemon jackets in closet
     */
    public int getClosetSize() {
        return 0; // stub
    }


}
