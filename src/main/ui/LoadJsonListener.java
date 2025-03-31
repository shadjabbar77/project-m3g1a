package ui;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;
import persistence.JsonReader;

import java.util.ArrayList;

import java.io.IOException;

import java.awt.event.*;
import javax.swing.*;

// Represents a LoadJsonListener class that implements ActionListener
// Loads lululemon jacket closet data from a JSON file and updates the GUI list display
// code references used for learning: 
// How to Use Icons: https://docs.oracle.com/javase/tutorial/uiswing/components/icon.html 
// How to Use Lists: https://docs.oracle.com/javase/tutorial/uiswing/components/list.html 
// Smart Home UI: https://github.students.cs.ubc.ca/CPSC210/LongFormProblemStarters/tree/main/SmartHome/src/main/ui
public class LoadJsonListener implements ActionListener {
    private MyLululemonJacketCloset myLululemonJacketCloset;
    private JsonReader jsonReader;
    private JList<LululemonJacket> list;

    /*
     * EFFECTS: instantiates a new LoadJsonListener object with the given components
     * of: myLululemonJacketCloset, jsonReader, list
     */
    public LoadJsonListener(MyLululemonJacketCloset myLululemonJacketCloset,
            JsonReader jsonReader, JList<LululemonJacket> list) {
        this.myLululemonJacketCloset = myLululemonJacketCloset;
        this.jsonReader = jsonReader;
        this.list = list;
    }

    // MODIFIES: this.myLululemonJacketCloset, this.list
    // EFFECTS: loads the closet data from a JSON file and, updates the list model
    // with loaded jackets;
    // if loaded successfully, displays confirmation message
    // if loading is unsuccessful, it displays error message
    @Override
    public void actionPerformed(ActionEvent e) {
            myLululemonJacketCloset.setLoading(true);
        try {
            MyLululemonJacketCloset loadedCloset = jsonReader.read();

            //loadedCloset.setLoading(true);
            updateCloset(loadedCloset);
            
            myLululemonJacketCloset.setLoading(false);

            DefaultListModel<LululemonJacket> model = new DefaultListModel<>();
            for (LululemonJacket jacket : myLululemonJacketCloset.getLululemonJackets()) {
                model.addElement(jacket);
            }
            list.setModel(model);
            JOptionPane.showMessageDialog(null,
                    "Successfully loaded " + myLululemonJacketCloset.getName() + " from file.",
                    "load Successful", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null,
                    "Unable to load from file: " + ex.getMessage(),
                    "Load Error", JOptionPane.ERROR_MESSAGE);
        } 
    }
    

    // MODIFIES: this.myLululemonJacketCloset
    // EFFECTS: replaces jackets in myLululemonJacketCloset with jackets from
    // loadedCloset by first adding new jackets, then removing old ones
    private void updateCloset(MyLululemonJacketCloset loadedCloset) {
            myLululemonJacketCloset.setLoading(true);

        ArrayList<LululemonJacket> jacketsToRemove = new ArrayList<>();

        for (LululemonJacket jacket : myLululemonJacketCloset.getLululemonJackets()) {
            jacketsToRemove.add(jacket);
        }
    
        for (LululemonJacket jacket : jacketsToRemove) {
            myLululemonJacketCloset.removeLululemonJacket(jacket);
        }

       
        for (LululemonJacket jacket : loadedCloset.getLululemonJackets()) {
            myLululemonJacketCloset.addLululemonJacket(jacket);
        }
       
        myLululemonJacketCloset.setLoading(false);
    }
}
