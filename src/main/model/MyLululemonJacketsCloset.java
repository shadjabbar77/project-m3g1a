package model;

import java.util.ArrayList; 
import exceptions.EmptyClosetException;

// Represents a closet which holds lululemon jackets
public class MyLululemonJacketsCloset {
    private ArrayList<LululemonJacket> lululemonJackets;

    /* 
     * EFFECTS: constructs an empty list of lululemon jackets
    */
    public MyLululemonJacketsCloset() {
        this.lululemonJackets = new ArrayList<>();
    }

    /*
     * MODIFIES: this.lululemonJackets (ArrayList<LululemonJacket>)
     * EFFECTS: adds the provided Lululemon Jacket to the closet
     */
    public void addLululemonJacket(LululemonJacket lululemonJacket) {
        lululemonJackets.add(lululemonJacket);
    }

     /*
     * EFFECTS: returns the list of Lululemon jackets in the closet
     *          throws EmptyClosetException if the list is empty.
     */
    public ArrayList<LululemonJacket> viewLululemonJackets() {
        if (lululemonJackets.isEmpty()) {
            throw new EmptyClosetException("The closet is empty!");
        }
        return lululemonJackets;
    }

     /*
     * MODIFIES: this.lululemonJackets (ArrayList<LululemonJacket>)
     * EFFECTS: removes the provided Lululemon Jacket from the closet if it exists
     *          in the case of duplicates, removes one occurance
     */
    public void removeLululemonJacket(LululemonJacket lululemonJacket) {
        lululemonJackets.remove(lululemonJacket);
    }

    /*
     * EFFECTS: returns the number of lululemon jackets in closet
     */
    public int getClosetSize() {
        return lululemonJackets.size(); 
    }


}
