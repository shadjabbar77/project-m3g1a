package ui;

import java.awt.event.*;
import javax.swing.*;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;

// Represents a ViewAvailableLululemonJacketsListener class which implements ActionListener that 
// displays only the available Lululemon jackets from a MyLululemonJacketCloset object when the
// View Available Lululemon Jackets is pressed.
// code references used for learning: 
// How to Use Icons: https://docs.oracle.com/javase/tutorial/uiswing/components/icon.html 
// How to Use Lists: https://docs.oracle.com/javase/tutorial/uiswing/components/list.html 
// Smart Home UI: https://github.students.cs.ubc.ca/CPSC210/LongFormProblemStarters/tree/main/SmartHome/src/main/ui
public class ViewAvailableLululemonJacketsListener implements ActionListener {
    private JList<LululemonJacket> list;
    private MyLululemonJacketCloset myLululemonJacketCloset;

    // MODIFIES: this
    // EFFECTS: instantiates ViewAvailableLululemonJacketsListener with the provided
    // list and myLululemonJacketCloset
    public ViewAvailableLululemonJacketsListener(
            JList<LululemonJacket> list,
            MyLululemonJacketCloset myLululemonJacketCloset) {
        this.list = list;
        this.myLululemonJacketCloset = myLululemonJacketCloset;
    }

    // REQUIRES: e is a valid ActionEvent initiated by a GUI component
    // MODIFIES: list, list model, list selection state, list viewport position
    // EFFECTS: updates the Jlist to display only available lululemon jackets in the
    // closet
    public void actionPerformed(ActionEvent e) {
        clearAndSetModelToAvailableLululemonJackets();
        selectFirstJacketIfOneIsContainedWithinCloset();
        refreshListDisplay();
    }

    // REQUIRES: list to be instantiated with a DefaultListModel
    // MODIFIES: list (list's model content)
    // EFFECTS: removes all jackets from list model and sets the model to add only
    // the available lululemon jackets from the closet
    public void clearAndSetModelToAvailableLululemonJackets() {
        DefaultListModel<LululemonJacket> listModel = (DefaultListModel<LululemonJacket>) list.getModel();
        listModel.clear();
        for (LululemonJacket jacket : myLululemonJacketCloset.filterAvailableLululemonJackets(true)) {
          //  if (jacket.getAvailabilityStatus()) {
                listModel.addElement(jacket);
          //  }
        }
        list.setModel(listModel);
    }

    // REQUIRES: list has been set to contain available lululemon jackets with a
    // DefaultListModel
    // MODIFIES: list (the selection state and viewport position of list)
    // EFFECTS: if list size is 1 or more, selects and displays first jacket in the
    // list
    public void selectFirstJacketIfOneIsContainedWithinCloset() {
        DefaultListModel<LululemonJacket> listModel = (DefaultListModel<LululemonJacket>) list.getModel();
        if (listModel.getSize() > 0) {
            list.setSelectedIndex(0);
            list.ensureIndexIsVisible(0);
        }
    }

    // MODIFIES: list (list's visual appearance)
    // EFFECTS: refreshes the list display to reflect any changes made to the model
    public void refreshListDisplay() {
        list.repaint();
        list.revalidate();
    }

}
