package ui;

import java.awt.event.ActionEvent;
import java.io.FileNotFoundException;

import model.MyLululemonJacketCloset;
import persistence.JsonWriter;

import javax.swing.JOptionPane;
import java.awt.event.*;

// Represents a SaveJsonListener class which implements ActionListener.
// saving the MyLululemonJacketCloset data to a JSON file upon
// pressing the "save to file" gui button, displaying success or
// error messages, respectively, within the gui after user presses 
// the "save to file" gui button.
public class SaveJsonListener implements ActionListener {
    private MyLululemonJacketCloset myLululemonJacketCloset;
    private JsonWriter jsonWriter;

    // MODIFIES: this
    // REQUIRES: instantiates a new SaveJsonListener with the provided My Lululemon Jacket Closet and JSON writer
    public SaveJsonListener(MyLululemonJacketCloset myLululemonJacketCloset, JsonWriter jsonWriter) {
        this.myLululemonJacketCloset = myLululemonJacketCloset;
        this.jsonWriter = jsonWriter;
    }

        // MODIFIES: jsonWriter's internal state, file system 
        // EFFECTS: saves the current state of the closet to a JSON file
        // if save is successful, displays success message 
        // if file cannot be accessed, displays error message 
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                jsonWriter.open();
                jsonWriter.write(myLululemonJacketCloset);
                jsonWriter.close();
                JOptionPane.showMessageDialog(null,
                "Successfully saved " + myLululemonJacketCloset.getName() + " to file.",
                "Save Successful", JOptionPane.INFORMATION_MESSAGE);
            } catch (FileNotFoundException ex) {
                JOptionPane.showMessageDialog(null,
                "unable to save to file: " + ex.getMessage(),
                "Save Error", JOptionPane.ERROR_MESSAGE);
            }
    
        }


    
}
