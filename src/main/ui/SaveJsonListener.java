package ui;

import java.io.FileNotFoundException;

import model.MyLululemonJacketCloset;
import persistence.JsonWriter;

import javax.swing.JOptionPane;
import java.awt.event.*;

// Represents a SaveJsonListener class which implements ActionListener,
// saving the MyLululemonJacketCloset data to a JSON file upon
// pressing the "save to file" gui button, displaying success or
// error messages, respectively.
// code references used for learning: 
// How to Use Icons: https://docs.oracle.com/javase/tutorial/uiswing/components/icon.html 
// How to Use Lists: https://docs.oracle.com/javase/tutorial/uiswing/components/list.html 
// Smart Home UI: https://github.students.cs.ubc.ca/CPSC210/LongFormProblemStarters/tree/main/SmartHome/src/main/ui
public class SaveJsonListener implements ActionListener {
    private MyLululemonJacketCloset myLululemonJacketCloset;
    private JsonWriter jsonWriter;

    // MODIFIES: this
    // EFFECTS: instantiates a new SaveJsonListener with the provided My Lululemon
    // Jacket Closet and JSON writer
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
