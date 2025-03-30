package ui;

import java.awt.event.*;
import javax.swing.*;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;

// Represents a ViewAvailableLululemonJacketsListener class which implements ActionListener that 
// displays only the available Lululemon jackets from a MyLululemonJacketCloset object when the
// View Available Lululemon Jackets is pressed.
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
    // MODIFIES: list
    // EFFECTS: clears the list model, adds all available jackets from
    // myLululemonJacketCloset,
    // if the list is not empty, selects the first item and refreshes the list
    // display through repaint and revalidate
    public void actionPerformed(ActionEvent e) {
        DefaultListModel<LululemonJacket> listModel = (DefaultListModel<LululemonJacket>) list.getModel();
        listModel.clear();

        for (LululemonJacket jacket : myLululemonJacketCloset.getLululemonJackets()) {
            if (jacket.getAvailabilityStatus()) {
                listModel.addElement(jacket);
            }
        }
        list.setModel(listModel);
        if (listModel.getSize() > 0) {
            list.setSelectedIndex(0);
            list.ensureIndexIsVisible(0);
        }

        list.repaint();
        list.revalidate();
    }

}
