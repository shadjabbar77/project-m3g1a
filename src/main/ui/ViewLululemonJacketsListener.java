package ui;

import java.awt.event.ActionListener;

import java.awt.event.*;
import javax.swing.*;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;

// Represents a ViewLululemonJacketsListener class which implements ActionListener that displays all of the Lululemon jackets within the closet when ViewLululemonJacketsButton is pressed, , and 
public class ViewLululemonJacketsListener implements ActionListener {
    
    public ViewLululemonJacketsListener(
     JList<LululemonJacket> list,
     MyLululemonJacketCloset myLululemonJacketCloset)
      {
        // stub
    }

    // REQUIRES: e represents an ActionEvent initiated by a GUI component
    // MODIFIES: list, list model
    // EFFECTS: updates the Jlist to display all lululemon jackets in the closet 
    public void actionPerformed(ActionEvent e) {
         // stub
    }

    // REQUIRES: list to be instantiated with a DefaultListModel
    // MODIFIES: list (list's model content)
    // EFFECTS: removes all jackets from list model and sets the model to add all of the current lululemon jackets from the closet 
    private void clearAndSetModelToCurrentLululemonJackets() {
        // stub
    }

    // REQUIRES: list has been set to contain current lululemon jackets with a DefaultListModel
    // MODIFIES: list (the selection state and viewport position of list)
    // EFFECTS: if list size is 1 or more, selects and displays first jacket in the list
    private void selectFirstJacketIfOneIsContainedWithinCloset() {
        // stub
    }

    // MODIFIES: list (list's visual appearance)
    // EFFECTS: refreshes the list display to reflect any changes made to the model
    private void refreshListDisplay() {
         // stub
    }


}