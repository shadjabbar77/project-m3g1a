package ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;

// Represents AddLululemonJacketListener class for MyLululemonJacketClosetGUI that handles the function of adding Lululemon Jackets to the closet.
// Responds to button actions to create new jacket objects from text fields inputted by the user.
// Updates the jacket list display once the view jacket buttons are pressed. 
// Carries out text field validation.
// Carries out enabling and disabling the addLululemonJacketButton. 
// Implements ActionListener for the addLululemonJacketButton.
// Implements DocumentListener for the inputted texts' field validation.
class AddLululemonJacketListener implements ActionListener, DocumentListener {

    /*
     * REQUIRES: jacketColor to be non-null
     * MODIFIES: this
     * EFFECTS: instantiates a new AddLululemonJacketListener with the given components and model
     */
    public AddLululemonJacketListener(JButton addLululemonJacketButton, 
    JTextField jacketColor,
     JTextField jacketFabric,
     JTextField jacketLength,
     JCheckBox availabilityCheckbox,
     JList<LululemonJacket> list,
     MyLululemonJacketCloset myLululemonJacketCloset)
     {
        //stub
     }
      

     /*
      * REQUIRES: e is a valid ActionEvent
      * MODIFIES: jacketColor, jacketFabric, jacketLength text fields, myLululemonJacketCloset, list
      * EFFECTS: creates a new LululemonJacket with data from user inputted text fields and then
      * adds the LululemonJacket to the closet, clears input text fields,
      * updates the GUI list, and selects the newly added jacket
      */
    public void actionPerformed(ActionEvent e) {
      //stub
    }

    /*
     * REQUIRES: e is a valid DocumentEvent
     * MODIFIES: addLululemonJacketButton
     * EFFECTS: enables the addLululemonJacketButton button when text is inputted
     */
    public void insertUpdate(DocumentEvent e) {
        //stub
    }

    /*
     * REQUIRES: e is a valid DocumentEvent
     * MODIFIES: addLululemonJacketButton
     * EFFECTS: calls handleEmptyTextField, if the inputted text field becomes empty, the add button is disabled  
     */
    public void removeUpdate(DocumentEvent e) {
        //stub
    }

    /*
     * REQUIRES:  e is a valid DocumentEvent
     * MODIFIES: addLululemonJacketButton
     * EFFECTS: enables the addLululemonJacketButton button if the text field is not empty
     */
    public void changedUpdate(DocumentEvent e) {
        //stub
    }

    /*
     * MODIFIES: addLululemonJacketButton, alreadyEnabled
     * EFFECTS: enables the addLululemonJacketButton button if not already enabled
     */
    private void enableButton() {
        //stub
    }

    /*
     * REQUIRES:  e is a valid DocumentEvent
     * MODIFIES: addLululemonJacketButton, alreadyEnabled
     * EFFECTS: if the text field is empty and returns true, disables the add button,
     * otherwise, returns false
     */
    private boolean handleEmptyTextField(DocumentEvent e) {
        //stub
    }
}