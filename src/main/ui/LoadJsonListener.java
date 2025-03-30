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
    private MyLululemonJacketCloset myLululemonJacketCloset;
    private JsonReader jsonReader;
    private JList<LululemonJacket> list;

    /*
     * EFFECTS: instantiates a new LoadJsonListener object with the given components
     * of
     * myLululemonJacketCloset, jsonReader, list
     */
    public LoadJsonListener(MyLululemonJacketCloset myLululemonJacketCloset,
            JsonReader jsonReader, JList<LululemonJacket> list) {
        // this.loadButton = loadButton;
        this.myLululemonJacketCloset = myLululemonJacketCloset;
        this.jsonReader = jsonReader;
        this.list = list;
    }

    // EFFECTS: loads the closet data from a JSON file and,
    // if loaded successfully, displays confirmation message
    // if loading is unsuccessful, it displays error message
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            MyLululemonJacketCloset loadedCloset = jsonReader.read();
            updateCloset(loadedCloset);

            DefaultListModel<LululemonJacket> emptyModel = new DefaultListModel<>();
            list.setModel(emptyModel);

            JOptionPane.showMessageDialog(null,
                    "Succesfully loaded " + myLululemonJacketCloset.getName() + " from file.",
                    "load Successful", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null,
                    "Unable to load from file: " + ex.getMessage(),
                    "Load Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this.myLululemonJacketCloset
    // EFFECTS: clears all jackets from myLululemonJacketCloset and
    // replaces them with jackets from loadedCloset
    private void updateCloset(MyLululemonJacketCloset loadedCloset) {
        while (myLululemonJacketCloset.getLululemonJackets().size() > 0) {
            myLululemonJacketCloset.getLululemonJackets().remove(0);
        }

        for (LululemonJacket jacket : loadedCloset.getLululemonJackets()) {
            myLululemonJacketCloset.addLululemonJacket(jacket);
        }
    }

}
