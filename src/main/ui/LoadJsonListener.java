package ui;

import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;
import persistence.JsonReader;

import java.io.IOException;

import java.awt.event.*;
import javax.swing.*;

// Represents a LoadJsonListener class that implements ActionListener
// Loads lululemon jacket closet data from a JSON file

public class LoadJsonListener implements ActionListener {
   
    /*
     * EFFECTS: instantiates a new LoadJsonListener object with the given components of 
     * myLululemonJacketCloset, jsonReader, list
     */
    public LoadJsonListener(MyLululemonJacketCloset myLululemonJacketCloset,
            JsonReader jsonReader, JList<LululemonJacket> list) {
        // stub
    }

    // EFFECTS: loads the closet data from a JSON file and,
    // if loaded successfully, displays confirmation message
    // if loading is unsuccessful, it displays error message
    @Override
    public void actionPerformed(ActionEvent e) {
         // stub
    }

    // MODIFIES: this.myLululemonJacketCloset
    // EFFECTS: clears all jackets from myLululemonJacketCloset and 
    // replaces them with jackets from loadedCloset
    private void updateCloset(MyLululemonJacketCloset loadedCloset) {
        // stub
    }
    
}
