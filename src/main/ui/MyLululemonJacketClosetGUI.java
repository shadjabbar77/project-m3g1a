package ui;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;
import persistence.JsonWriter;
import persistence.JsonReader;

import javax.swing.*;
import java.awt.*;

/**
 * Represents the main GUI for the My Lululemon Jacket Closet application.
 * Allows users to add Lululemon Jackets to a closet and view available
 * Lululemon Jackets.
 */
public class MyLululemonJacketClosetGUI extends JFrame {
    public static final int mainFrameIndex = 0; // TODO: CHECK PROPER NAMING CONVENTIONS

    public static final int WIDTH = 600;
    public static final int HEIGHT = 400;
    private MyLululemonJacketCloset myLululemonJacketCloset;
    private JList<LululemonJacket> list;
    private JButton addLululemonJacketButton;
    private JButton viewAvailableLululemonJacketsButton;
    private JTextField jacketColor;
    private JTextField jacketFabric;
    private JTextField jacketLength;
    private JCheckBox availabilityCheckbox;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private JButton saveButton;
    private JButton loadButton;
    private JButton viewLululemonJacketsButton;
    private static final String JSON_STORE = "./data/mylululemonjacketcloset.json";

    // MODIFIES: this
    // EFFECTS: creates MyLululemonJacketClosetGUI
    private MyLululemonJacketClosetGUI() {
        super("My Lululemon Jacket Closet Management");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        myLululemonJacketCloset = new MyLululemonJacketCloset("My Lululemon Jacket Closet");

        DefaultListModel<LululemonJacket> listModel = new DefaultListModel<>();
        list = new JList<>(listModel);

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setSelectedIndex(0);
        // list.addListSelectionListener(this);
        list.setVisibleRowCount(5);
        JScrollPane listScrollPane = new JScrollPane(list);
        listScrollPane.setPreferredSize(new Dimension(200, 300));

        jacketColor = new JTextField(12);
        jacketFabric = new JTextField(12);
        jacketLength = new JTextField(12);
        availabilityCheckbox = new JCheckBox("Available");

        jacketColor.setMaximumSize(new Dimension(110, 50));
        jacketFabric.setMaximumSize(new Dimension(110, 50));
        jacketLength.setMaximumSize(new Dimension(110, 50));

        setupButtons();
        setupActionListeners();
        setupLayout(listScrollPane);

        ClosetImagePanelGUI closetImagePanelGUI = new ClosetImagePanelGUI("src/main/images/jacket.jpeg");
        getContentPane().add(closetImagePanelGUI, BorderLayout.EAST);
        setLocationRelativeTo(null);

        ((JComponent) closetImagePanelGUI).setPreferredSize(new Dimension(400, 600));
        pack();

        setVisible(true);

    }

    // MODIFIES: this
    // EFFECTS: sets up buttons for the GUI
    private void setupButtons() {
        addLululemonJacketButton = new JButton("Add Lululemon Jacket");
        viewAvailableLululemonJacketsButton = new JButton("View Available Lululemon Jackets");
        saveButton = new JButton("Save Data To File");
        loadButton = new JButton("Load Data From File");
        viewLululemonJacketsButton = new JButton("View Lululemon Jackets");

        // addLululemonJacketButton.setActionCommand("Add Lululemon Jacket");
        // viewAvailableLululemonJacketsButton.setActionCommand("View Available
        // Lululemon Jackets Listener");
        // viewLululemonJacketsButton.setActionCommand("View Lululemon Jackets
        // Listener");

        // saveButton.setActionCommand("Save Data To File");
        // loadButton.setActionCommand("Load Data From File");

    }

    // REQUIRES: all GUI components have been initialized
    // MODIFIES: this
    // EFFECTS: sets up action listeners for buttons and text fields
    private void setupActionListeners() {

        AddLululemonJacketListener addLululemonJacketListener = new AddLululemonJacketListener(addLululemonJacketButton,
                jacketColor, jacketFabric, jacketLength, availabilityCheckbox, list, myLululemonJacketCloset);

        ViewAvailableLululemonJacketsListener viewAvailableLululemonJacketsListener = new ViewAvailableLululemonJacketsListener(
                list, myLululemonJacketCloset);

        ViewLululemonJacketsListener viewLululemonJacketsListener = new ViewLululemonJacketsListener(list,
                myLululemonJacketCloset);

        SaveJsonListener saveJsonListener = new SaveJsonListener(myLululemonJacketCloset, jsonWriter);
        LoadJsonListener loadJsonListener = new LoadJsonListener(myLululemonJacketCloset, jsonReader, list);

        AddLululemonJacketListener addListener = new AddLululemonJacketListener(addLululemonJacketButton, jacketColor,
                jacketFabric,
                jacketLength, availabilityCheckbox, list, myLululemonJacketCloset);

        jacketColor.getDocument().addDocumentListener(addListener);
        jacketFabric.getDocument().addDocumentListener(addListener);
        jacketLength.getDocument().addDocumentListener(addListener);

        addLululemonJacketButton.addActionListener(addLululemonJacketListener);
        viewAvailableLululemonJacketsButton
                .addActionListener(new ViewAvailableLululemonJacketsListener(list, myLululemonJacketCloset));
        viewLululemonJacketsButton.addActionListener(new ViewLululemonJacketsListener(list, myLululemonJacketCloset));
        saveButton.addActionListener(saveJsonListener);
        loadButton.addActionListener(loadJsonListener);

        jacketColor.addActionListener(addLululemonJacketListener);
        jacketFabric.addActionListener(addLululemonJacketListener);
        jacketLength.addActionListener(addLululemonJacketListener);

        jacketColor.addActionListener(viewAvailableLululemonJacketsListener);
        jacketFabric.addActionListener(viewAvailableLululemonJacketsListener);
        jacketLength.addActionListener(viewAvailableLululemonJacketsListener);

        jacketColor.addActionListener(viewLululemonJacketsListener);
        jacketFabric.addActionListener(viewLululemonJacketsListener);
        jacketLength.addActionListener(viewLululemonJacketsListener);

    }

    // MODIFIES: this
    // EFFECTS: sets up the layout of the GUI components
    private void setupLayout(JScrollPane listScrollPane) {
        // Create a panel that uses BoxLayout.
        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new BoxLayout(buttonPane,
                BoxLayout.LINE_AXIS));

        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(new JSeparator(SwingConstants.VERTICAL));
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(jacketColor);
        buttonPane.add(jacketFabric);
        buttonPane.add(jacketLength);
        buttonPane.add(availabilityCheckbox);
        buttonPane.add(addLululemonJacketButton);
        buttonPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JPanel viewButtonPane = new JPanel();
        viewButtonPane.setLayout(new BoxLayout(viewButtonPane, BoxLayout.LINE_AXIS));
        viewButtonPane.add(viewAvailableLululemonJacketsButton);
        viewButtonPane.add(viewLululemonJacketsButton);
        viewButtonPane.add(Box.createHorizontalStrut(10));
        viewButtonPane.add(saveButton);
        viewButtonPane.add(Box.createHorizontalStrut(5));
        viewButtonPane.add(loadButton);
        viewButtonPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        add(listScrollPane, BorderLayout.CENTER);
        add(buttonPane, BorderLayout.NORTH);
        add(viewButtonPane, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        new MyLululemonJacketClosetGUI();
    }

}
