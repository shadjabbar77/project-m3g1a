package ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;

// Represents AddLululemonJacketListener class for MyLululemonJacketClosetGUI 
// that handles the function of adding Lululemon Jackets to the closet.
// Responds to button actions to create new jacket objects from text fields inputted by the user.
// Updates the jacket list display once the view jacket buttons are pressed. 
// Carries out text field validation.
// Carries out enabling and disabling the addLululemonJacketButton. 
// Implements ActionListener for the addLululemonJacketButton.
// Implements DocumentListener for the inputted texts' field validation.
// code references used for learning: 
// How to Use Icons: https://docs.oracle.com/javase/tutorial/uiswing/components/icon.html 
// How to Use Lists: https://docs.oracle.com/javase/tutorial/uiswing/components/list.html 
// Smart Home UI: https://github.students.cs.ubc.ca/CPSC210/LongFormProblemStarters/tree/main/SmartHome/src/main/ui 
public class AddLululemonJacketListener implements ActionListener, DocumentListener {
    private boolean alreadyEnabled = false;
    private JButton addLululemonJacketButton;
    private JTextField jacketColor;
    private JTextField jacketFabric;
    private JTextField jacketLength;
    private JCheckBox availabilityCheckbox;
    private JList<LululemonJacket> list;
    private MyLululemonJacketCloset myLululemonJacketCloset;

    /*
     * REQUIRES: jacketColor to be non-null
     * MODIFIES: this
     * EFFECTS: instantiates a new AddLululemonJacketListener with the given
     * components and model consisting of addLululemonJacketButton, jacketColor,
     * jacketFabric, jacketLength, availabilityCheckbox, list,
     * myLululemonJacketCloset
     */
    public AddLululemonJacketListener(JButton addLululemonJacketButton,
            JTextField jacketColor,
            JTextField jacketFabric,
            JTextField jacketLength,
            JCheckBox availabilityCheckbox,
            JList<LululemonJacket> list,
            MyLululemonJacketCloset myLululemonJacketCloset) {
        this.addLululemonJacketButton = addLululemonJacketButton;
        this.jacketColor = jacketColor;
        this.jacketFabric = jacketFabric;
        this.jacketLength = jacketLength;
        this.availabilityCheckbox = availabilityCheckbox;
        this.list = list;
        this.myLululemonJacketCloset = myLululemonJacketCloset;

    }

    /*
     * REQUIRES: e is a valid ActionEvent initiated by a GUI component
     * MODIFIES: myLululemonJacketCloset, list 
     * EFFECTS: creates a new LululemonJacket with data from user inputted text
     * fields and then adds the LululemonJacket to the closet, clears input text
     * fields, updates the GUI list, and selects the newly added jacket
     */
    public void actionPerformed(ActionEvent e) {
        String color = jacketColor.getText();
        String fabric = jacketFabric.getText();
        String length = jacketLength.getText();
        boolean available = availabilityCheckbox.isSelected();

        if (!validateColorInput(color)) {
            return;
        }

        int index = getInsertionIndex();

        LululemonJacket lululemonJacket = new LululemonJacket(color, fabric, length);
        if (!available) {
            lululemonJacket.setAvailabilityStatus(false);
        }

        myLululemonJacketCloset.addLululemonJacket(lululemonJacket);

        resetListModel();

        clearInputTextFields();

        selectLululemonJacketInList(index);

    }

    /*
     * EFFECTS: if the color inputted by the user is empty, produces a beep sound
     * and focuses on the color field,
     * if color is not empty, returns true,
     * returns false otherwise
     */
    private boolean validateColorInput(String color) {
        if (color.equals("")) {
            Toolkit.getDefaultToolkit().beep();
            jacketColor.requestFocusInWindow();
            jacketColor.selectAll();
            return false;
        }
        return true;
    }

    /*
     * REQUIRES: list is instantiated
     * EFFECTS: computes the index for adding a new jacket, respectively, in the
     * list based on current selection,
     * returns the index to use for the addition of the new jacket
     */
    private int getInsertionIndex() {
        int index = list.getSelectedIndex();
        if (index == -1) {
            index = 0;
        } else {
            index++;
        }
        return index;
    }

    /*
     * REQUIRES: list is instantiated
     * MODIFIES: list's model (replaces with an empty model)
     * EFFECTS: replaces the current list model with a new empty DefaultListModel
     */
    private void resetListModel() {
        DefaultListModel<LululemonJacket> emptyModel = new DefaultListModel<>();
        list.setModel(emptyModel);
    }

    /*
     * REQUIRES: jacketColor, jacketFabric, jacketLength text fields are initialized
     * MODIFIES: jacketColor, jacketFabric, jacketLength text fields are initialized
     * and their focus
     * EFFECTS: sets focus to each text field starting from the color to then fabric
     * and lastly to length,
     * also clears the content of all jacket input text fields
     */
    private void clearInputTextFields() {
        jacketColor.requestFocusInWindow();
        jacketColor.setText("");
        jacketFabric.requestFocusInWindow();
        jacketFabric.setText("");
        jacketLength.requestFocusInWindow();
        jacketLength.setText("");
    }

    /*
     * REQUIRES: list is instantiated, index is a valid integer (within list's
     * bounds of size)
     * MODIFIES: list (list's selection state and visibility)
     * EFFECTS: selects the jacket at the selected index and ensure's it is visible
     * in the viewport
     */
    private void selectLululemonJacketInList(int index) {
        list.setSelectedIndex(index);
        list.ensureIndexIsVisible(index);
    }

    /*
     * REQUIRES: e is a valid DocumentEvent
     * MODIFIES: addLululemonJacketButton
     * EFFECTS: enables the addLululemonJacketButton button when text is inputted
     */
    public void insertUpdate(DocumentEvent e) {
        enableButton();
    }

    /*
     * REQUIRES: e is a valid DocumentEvent
     * MODIFIES: addLululemonJacketButton
     * EFFECTS: calls handleEmptyTextField, if the inputted text field becomes
     * empty, the add button is disabled
     */
    public void removeUpdate(DocumentEvent e) {
        handleEmptyTextField(e);
    }

    /*
     * REQUIRES: e is a valid DocumentEvent
     * MODIFIES: addLululemonJacketButton
     * EFFECTS: enables the addLululemonJacketButton button if the text field is not
     * empty
     */
    public void changedUpdate(DocumentEvent e) {
        if (!handleEmptyTextField(e)) {
            enableButton();
        }
    }

    /*
     * MODIFIES: addLululemonJacketButton, alreadyEnabled
     * EFFECTS: enables the addLululemonJacketButton button if not already enabled
     */
    private void enableButton() {
        if (!alreadyEnabled) {
            addLululemonJacketButton.setEnabled(true);
        }
    }

    /*
     * REQUIRES: e is a valid DocumentEvent
     * MODIFIES: addLululemonJacketButton, alreadyEnabled
     * EFFECTS: if the text field is empty and returns true, disables the add
     * button,
     * otherwise, returns false
     */
    private boolean handleEmptyTextField(DocumentEvent e) {
        if (e.getDocument().getLength() <= 0) {
            addLululemonJacketButton.setEnabled(false);
            alreadyEnabled = false;
            return true;
        }
        return false;
    }
}