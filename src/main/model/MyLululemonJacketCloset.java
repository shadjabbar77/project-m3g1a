package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

import java.util.Collections;
import java.util.List;

import exceptions.EmptyException;

// Represents a closet which holds lululemon jackets
// JSON implementation code structure credit from: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public class MyLululemonJacketCloset implements Writable {
    private String name;
    private ArrayList<LululemonJacket> lululemonJackets;
    private boolean isLoading = false;

    /*
     * EFFECTS: constructs a closet with a name and an empty list of lululemon
     * jackets
     */
    public MyLululemonJacketCloset(String name) {
        this.name = name;
        this.lululemonJackets = new ArrayList<>();
    }

    /*
     * MODIFIES: this.lululemonJackets (ArrayList<LululemonJacket>)
     * EFFECTS: adds the provided Lululemon Jacket to the closet
     */
    public synchronized void addLululemonJacket(LululemonJacket lululemonJacket) {
        this.lululemonJackets.add(lululemonJacket);

        if (!isLoading) {
            synchronized (EventLog.getInstance()) {
                EventLog.getInstance().logEvent(new Event("Added A Lululemon Jacket to " + this.getName() + "!"));
            }
        }
    }

    // MODIFIES: lululemonJackets
    // EFFECTS: produces a filtered list of lululemon jackets, if boolean it
    // revieves is true, produces available
    // otherwise, produces unavailable jackets within list
    public synchronized ArrayList<LululemonJacket> filterAvailableLululemonJackets(boolean availabilityStatus) {
        ArrayList<LululemonJacket> filteredAvailableLululemonJackets = new ArrayList<>();
        for (LululemonJacket lululemonJacket : lululemonJackets) {
            if (lululemonJacket.getAvailabilityStatus() == availabilityStatus) {
                filteredAvailableLululemonJackets.add(lululemonJacket);
            }
        }

        if (!isLoading) {
            synchronized (EventLog.getInstance()) {
                EventLog.getInstance().logEvent(new Event("Closet was filtered " 
                        + "to view only " + "Available Lululemon Jackets within "
                        + this.getName() + "!"));

            }

        }

        return filteredAvailableLululemonJackets;
    }

    public synchronized void setLoading(boolean loading) {
        if (isLoading && !loading) {
            EventLog.getInstance().logEvent(new Event("Jackets were loaded from Json file: "
                    + "mylululemonjacketcloset.json"));

        }
        isLoading = loading;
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
     * throws EmptyException if the list is empty.
     */
    public ArrayList<LululemonJacket> viewLululemonJackets() {
        if (lululemonJackets.isEmpty()) {
            throw new EmptyException("The closet is empty!");
        }
        return lululemonJackets;
    }

    /*
     * MODIFIES: this.lululemonJackets (ArrayList<LululemonJacket>)
     * EFFECTS: removes the provided Lululemon Jacket from the closet if it exists
     * in the case of duplicates, removes one occurance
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
