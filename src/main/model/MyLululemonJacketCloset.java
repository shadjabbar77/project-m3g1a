package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

import java.util.Collections;
import java.util.List;

import exceptions.EmptyException;

// Represents a closet which holds lululemon jackets
public class MyLululemonJacketCloset implements Writable {
    private String name;
    private ArrayList<LululemonJacket> lululemonJackets;

    /*
     * EFFECTS: constructs a closet with a name and an empty list of lululemon jackets 
     */
    public MyLululemonJacketCloset(String name) {
        this.name = name;
        this.lululemonJackets = new ArrayList<>();
    }

    /*
     * MODIFIES: this.lululemonJackets (ArrayList<LululemonJacket>)
     * EFFECTS: adds the provided Lululemon Jacket to the closet
     */
    public void addLululemonJacket(LululemonJacket lululemonJacket) {
        lululemonJackets.add(lululemonJacket);
    }

     // EFFECTS: returns an unmodifiable list of Lululemon Jackets in the closet
    public List<LululemonJacket> getLululemonJackets() {
        return Collections.unmodifiableList(lululemonJackets);
    }

    public String getName() {
        return name;
    }

    /*
     * EFFECTS: returns the list of Lululemon jackets in the closet
     *          throws EmptyException if the list is empty.
     */
    public ArrayList<LululemonJacket> viewLululemonJackets() {
        if (lululemonJackets.isEmpty()) {
            throw new EmptyException("The closet is empty!");
        }
        return lululemonJackets;
    }

    // EFFECTS: returns number of lululemon jackets in the closet
    public int numLululemonJackets() {
        return lululemonJackets.size();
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


    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("lululemonJackets", lululemonJacketsToJson());
        return json;
    }

    // EFFECTS: returns lululemon jackets in this closet as a JSON array
    private JSONArray lululemonJacketsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (LululemonJacket j : lululemonJackets) {
            jsonArray.put(j.toJson());
        }

        return jsonArray;
    }

}
