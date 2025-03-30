package ui;

import javax.swing.*;
import java.awt.*;

// Represents a custom JPanel that loads and displays an image of a pink jacket from the specified path
// image from: https://www.vectorstock.com/royalty-free-vector/cartoon-women-jacket-on-white-background-vector-38216184
// code references used for learning: 
// How to Use Icons: https://docs.oracle.com/javase/tutorial/uiswing/components/icon.html 
// How to Use Lists: https://docs.oracle.com/javase/tutorial/uiswing/components/list.html 
// Smart Home UI: https://github.students.cs.ubc.ca/CPSC210/LongFormProblemStarters/tree/main/SmartHome/src/main/ui
public class ClosetImagePanelGUI extends JPanel {
    private ImageIcon jacketImageIcon;

    /*
     * EFFECTS: instantiates a new ClosetImagePanelGUI with the specified pink
     * jacket image
     */
    public ClosetImagePanelGUI(String imagePath) {

        setLayout(new BorderLayout());

        jacketImageIcon = new ImageIcon(imagePath);
        JLabel imageLabel = new JLabel(jacketImageIcon);

        add(imageLabel, BorderLayout.CENTER);

    }

    /*
     * REQUIRES: this JPanel is contained within a window component
     * MODIFIES: the parent window of this panel
     * EFFECTS: causes the parent window to resize to fit the contents it includes
     */
    public void packParent() {
        SwingUtilities.getWindowAncestor(this).pack();
    }

}
