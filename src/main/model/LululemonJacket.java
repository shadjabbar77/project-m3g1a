package model;

import exceptions.WashJacketException;

// Represents a Lululemon Jacket with a color, fabric, length, and an availability (to wear) status
public class LululemonJacket {
    private String color;
    private String fabric;
    private String length;
    private boolean availabilityStatus;

    /*
     * EFFECTS: constructs a new Lululemon Jacket with a color, fabric, length 
     *          with an available to wear (*clean*) status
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
     * EFFECTS: marks the Lululemon Jacket as unavailible to wear (*laundry*),
     *          throws WashJacketException if the provided Lululemon Jacket was previously available
     */
    public void markAsUnavailableToWear() {
        boolean wasAvailable = this.availabilityStatus;
        this.availabilityStatus = false; 
        if (wasAvailable) {
            throw new WashJacketException("Jacket is unavailable to wear! Wash Jacket :(");
        }
    }
}