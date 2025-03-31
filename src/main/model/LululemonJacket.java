package model;

import org.json.JSONObject;

import exceptions.AlreadyUnavailableException;
import persistence.Writable;

// Represents a Lululemon Jacket with a color, fabric, length, and an availability (to wear) status
// JSON implementation code structure credit from: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public class LululemonJacket implements Writable {
    private String color;
    private String fabric;
    private String length;
    private boolean availabilityStatus;
   
    /*
     * EFFECTS: constructs a new Lululemon Jacket with a color, fabric, length
     * with an available to wear (*clean*) status
     */
    public LululemonJacket(String color, String fabric, String length) {
        this.color = color;
        this.fabric = fabric;
        this.length = length;
        this.availabilityStatus = true;
    }

    public void setColor(String newColor) {
        this.color = newColor;
    }

    public void setFabric(String newFabric) {
        this.fabric = newFabric;
    }

    public void setLength(String newLength) {
        this.length = newLength;
    }


    public void setAvailabilityStatus(boolean newAvailabilityStatus) {
        this.availabilityStatus = newAvailabilityStatus;
    }

    public String getColor() {
        return color;
    }

    public String getFabric() {
        return fabric;
    }

    public String getLength() {
        return length;
    }

    public boolean getAvailabilityStatus() {
        return availabilityStatus;
    }

    /*
     * MODIFIES: this
     * EFFECTS: marks the Lululemon Jacket as availible to wear (*clean*)
     */
    public void markAsAvailableToWear() {
        this.availabilityStatus = true;
    }

    /*
     * MODIFIES: this
     * EFFECTS: marks the Lululemon Jacket as unavailible to wear (*laundry*)
     * throws AlreadyUnavailableException if given jacket is already unavailable to
     * wear
     */
    public void markAsUnavailableToWear() {
        if (!this.availabilityStatus) {
            throw new AlreadyUnavailableException("Jacket is already unavailable to wear!");
        }
        this.availabilityStatus = false;
    }

    /*
     * EFFECTS: returns a string representation of this jacket including its color,
     * fabric, length, and current availibility status
     */
    @Override
    public String toString() {
        return color + " " + fabric + " " + length + (getAvailabilityStatus() ? " (Available)" : " (Not Available)");
    }

    /*
     * EFFECTS: creates and returns a new JSONObject containing this jacket's color,
     * fabric, length, and current availibility status
     */
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("color", color);
        json.put("fabric", fabric);
        json.put("length", length);
        json.put("availabilityStatus", availabilityStatus);
        return json;
    }
}