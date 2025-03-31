package ui;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;
import model.Event;
import model.EventLog;
import persistence.JsonWriter;
import persistence.JsonReader;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.*;
import java.awt.*;

/**
 * Represents the main GUI for the My Lululemon Jacket Closet application.
 * Allows users to add Lululemon Jackets to a closet and view available
 * Lululemon Jackets, and save/load data to/from a JSON file.
 * code references used for learning:
 * How to Use Icons:
 * https://docs.oracle.com/javase/tutorial/uiswing/components/icon.html
 * How to Use Lists:
 * https://docs.oracle.com/javase/tutorial/uiswing/components/list.html
 * Smart Home UI:
 * https://github.students.cs.ubc.ca/CPSC210/LongFormProblemStarters/tree/main/SmartHome/src/main/ui
 */
public class MyLululemonJacketClosetGUI extends JFrame {
    public static final int MAIN_FRAME_INDEX = 0;
    public static final int WIDTH = 600;
    public static final int HEIGHT = 400;

    private static final String JSON_STORE = "./data/mylululemonjacketcloset.json";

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
    private AddLululemonJacketListener addLululemonJacketListener;
    private ViewAvailableLululemonJacketsListener viewAvailableLululemonJacketsListener;
    private ViewLululemonJacketsListener viewLululemonJacketsListener;
    private SaveJsonListener saveJsonListener;
    private LoadJsonListener loadJsonListener;
    private AddLululemonJacketListener addListener;
    private JLabel colorLabel;
    private JLabel fabricLabel;
    private JLabel lengthLabel;

    // MODIFIES: this
    // EFFECTS: creates MyLululemonJacketClosetGUI with title and all GUI components
    // initialized including frame, data structures and event listeners.
    private MyLululemonJacketClosetGUI() {
        super("My Lululemon Jacket Closet Management");
        initializeFrame();
        initializeDataStructures();
        JScrollPane listScrollPane = initializeListComponents();
        initializeTextFields();
        setupButtons();
        setupActionListeners();
        setupLayout(listScrollPane);
        setupImagePanel();
        finalizeFrame();

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleWindowClosing();
            }
        });
    }

    // EFFECTS: Handles the window closing event and prints events accordingly to
    // console
    private void handleWindowClosing() {
        java.util.List<Event> sortedEvents = new java.util.ArrayList<>();
        boolean hasLoadedFromJson = false;
        java.util.Date loadTime = null;

        for (Event event : EventLog.getInstance()) {
            if (event.getDescription().contains("Jackets were loaded from Json file")) {
                hasLoadedFromJson = true;
                loadTime = event.getDate();
                break;
            }
        }

        // Collect events, filtering appropriately
        for (Event event : EventLog.getInstance()) {
            // Skip "Added" events that happened at the exact same time as loading
            if (hasLoadedFromJson && event.getDescription().startsWith("Added")
                    &&
                    Math.abs(event.getDate().getTime() - loadTime.getTime()) < 1000) {
                continue;
            }
            sortedEvents.add(event);
        }

        // Sort events based on date
        sortedEvents.sort((e1, e2) -> e1.getDate().compareTo(e2.getDate()));

        // Print out the sorted events
        for (Event event : sortedEvents) {
            System.out.println(event.toString() + "\n");
        }
    }

    // MODIFIES: this
    // EFFECTS: instantiates the frame with size and close operation
    private void initializeFrame() {
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }

    // MODIFIES: this
    // EFFECTS: instantiates the data structures and file handlers
    private void initializeDataStructures() {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        myLululemonJacketCloset = new MyLululemonJacketCloset("My Lululemon Jacket Closet");
    }

    // MODIFIES: this
    // EFFECTS: instantiates the list and scroll pane components and,
    // returns the instantiated JScrollPane for the list
    private JScrollPane initializeListComponents() {
        DefaultListModel<LululemonJacket> listModel = new DefaultListModel<>();
        list = new JList<>(listModel);

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setSelectedIndex(0);

        list.setVisibleRowCount(5);
        JScrollPane listScrollPane = new JScrollPane(list);
        listScrollPane.setPreferredSize(new Dimension(200, 300));

        return listScrollPane;
    }

    // MODIFIES: this
    // EFFECTS: instantiates text fields and checkbox for jacket properties
    private void initializeTextFields() {

        jacketColor = new JTextField(12);
        jacketFabric = new JTextField(12);
        jacketLength = new JTextField(12);
        availabilityCheckbox = new JCheckBox("Available");

        jacketColor.setMaximumSize(new Dimension(110, 50));
        jacketFabric.setMaximumSize(new Dimension(110, 50));
        jacketLength.setMaximumSize(new Dimension(110, 50));

        colorLabel = new JLabel("Color:");
        fabricLabel = new JLabel("Fabric:");
        lengthLabel = new JLabel("Length:");
    }

    // MODIFIES: this
    // EFFECTS: sets up image panel in the east region of content pane
    private void setupImagePanel() {
        ClosetImagePanelGUI closetImagePanelGUI = new ClosetImagePanelGUI("src/main/images/jacket.jpeg");
        getContentPane().add(closetImagePanelGUI, BorderLayout.EAST);
        ((JComponent) closetImagePanelGUI).setPreferredSize(new Dimension(400, 600));
    }

    // MODIFIES: this
    // EFFECTS: finalizes frame setup by centering, packing and making visible
    private void finalizeFrame() {
        setLocationRelativeTo(null);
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

    }

    // REQUIRES: all GUI components have been initialized
    // MODIFIES: this
    // EFFECTS: sets up action listeners for buttons and text fields
    private void setupActionListeners() {
        createListeners();
        setupTextFieldDocumentListeners();
        setupButtonActionListeners();
        setupTextFieldActionListeners();
    }

    // REQUIRES: all GUI components have been initialized
    // MODIFIES: this
    // EFFECTS: creates all listener objects
    private void createListeners() {
        addLululemonJacketListener = new AddLululemonJacketListener(addLululemonJacketButton,
                jacketColor, jacketFabric, jacketLength, availabilityCheckbox, list, myLululemonJacketCloset);

        viewAvailableLululemonJacketsListener = new ViewAvailableLululemonJacketsListener(
                list, myLululemonJacketCloset);

        viewLululemonJacketsListener = new ViewLululemonJacketsListener(list,
                myLululemonJacketCloset);

        saveJsonListener = new SaveJsonListener(myLululemonJacketCloset, jsonWriter);
        loadJsonListener = new LoadJsonListener(myLululemonJacketCloset, jsonReader, list);

        addListener = new AddLululemonJacketListener(addLululemonJacketButton, jacketColor,
                jacketFabric,
                jacketLength, availabilityCheckbox, list, myLululemonJacketCloset);

    }

    // REQUIRES: all GUI components have been initialized
    // MODIFIES: this
    // EFFECTS: sets up document listeners for text fields
    private void setupTextFieldDocumentListeners() {
        jacketColor.getDocument().addDocumentListener(addListener);
        jacketFabric.getDocument().addDocumentListener(addListener);
        jacketLength.getDocument().addDocumentListener(addListener);
    }

    // REQUIRES: all GUI components have been initialized
    // MODIFIES: this
    // EFFECTS: sets up action listeners for buttons
    private void setupButtonActionListeners() {
        addLululemonJacketButton.addActionListener(addLululemonJacketListener);
        viewAvailableLululemonJacketsButton
                .addActionListener(new ViewAvailableLululemonJacketsListener(list, myLululemonJacketCloset));
        viewLululemonJacketsButton.addActionListener(new ViewLululemonJacketsListener(list, myLululemonJacketCloset));
        saveButton.addActionListener(saveJsonListener);
        loadButton.addActionListener(loadJsonListener);
    }

    // REQUIRES: all GUI components have been initialized
    // MODIFIES: this
    // EFFECTS: sets up action listeners for text fields
    private void setupTextFieldActionListeners() {
        setupAddJacketTextFieldListeners();
        setupViewAvailableJacketsTextFieldListeners();
        setupViewJacketsTextFieldListeners();
    }

    // REQUIRES: all GUI components have been initialized
    // MODIFIES: this
    // EFFECTS: sets up add jacket action listeners for text fields
    private void setupAddJacketTextFieldListeners() {
        jacketColor.addActionListener(addLululemonJacketListener);
        jacketFabric.addActionListener(addLululemonJacketListener);
        jacketLength.addActionListener(addLululemonJacketListener);
    }

    // REQUIRES: all GUI components have been initialized
    // MODIFIES: this
    // EFFECTS: sets up view available jackets action listeners for text fields
    private void setupViewAvailableJacketsTextFieldListeners() {
        jacketColor.addActionListener(viewAvailableLululemonJacketsListener);
        jacketFabric.addActionListener(viewAvailableLululemonJacketsListener);
        jacketLength.addActionListener(viewAvailableLululemonJacketsListener);
    }

    // REQUIRES: all GUI components have been initialized
    // MODIFIES: this
    // EFFECTS: sets up view (all current) jackets action listeners for text fields
    private void setupViewJacketsTextFieldListeners() {
        jacketColor.addActionListener(viewLululemonJacketsListener);
        jacketFabric.addActionListener(viewLululemonJacketsListener);
        jacketLength.addActionListener(viewLululemonJacketsListener);
    }

    // MODIFIES: this
    // EFFECTS: sets up the layout of the GUI components
    private void setupLayout(JScrollPane listScrollPane) {
        JPanel buttonPane = createButtonPane();
        JPanel viewButtonPane = createViewButtonPane();
        addComponentsToMainFrame(listScrollPane, buttonPane, viewButtonPane);
    }

    // MODIFIES: this
    // EFFECTS: instantiates the button panel for input fields, labels, checkbox,
    // and the
    // addLululemonJacketsButton
    private JPanel createButtonPane() {
        JPanel buttonPane = new JPanel();
        configureButtonPaneLayout(buttonPane);
        addComponentsToButtonPane(buttonPane);
        buttonPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        return buttonPane;
    }

    // MODIFIES: buttonPane
    // EFFECTS: sets the layout manager for the button panel
    private void configureButtonPaneLayout(JPanel buttonPane) {
        buttonPane.setLayout(new BoxLayout(buttonPane,
                BoxLayout.LINE_AXIS));
    }

    // MODIFIES: buttonPane
    // EFFECTS: adds all components to the button panel
    private void addComponentsToButtonPane(JPanel buttonPane) {
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(new JSeparator(SwingConstants.VERTICAL));
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(colorLabel);
        buttonPane.add(jacketColor);
        buttonPane.add(fabricLabel);
        buttonPane.add(jacketFabric);
        buttonPane.add(lengthLabel);
        buttonPane.add(jacketLength);
        buttonPane.add(availabilityCheckbox);
        buttonPane.add(addLululemonJacketButton);
    }

    // MODIFIES: this
    // EFFECTS: creates and configures the view button panel
    private JPanel createViewButtonPane() {
        JPanel viewButtonPane = new JPanel();
        configureViewButtonPaneLayout(viewButtonPane);
        addComponentsToViewButtonPane(viewButtonPane);
        viewButtonPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        return viewButtonPane;
    }

    // MODIFIES: viewButtonPane
    // EFFECTS: sets the layout manager for the view button panel
    private void configureViewButtonPaneLayout(JPanel viewButtonPane) {
        viewButtonPane.setLayout(new BoxLayout(viewButtonPane, BoxLayout.LINE_AXIS));
    }

    // MODIFIES: viewButtonPane
    // EFFECTS: adds all the components to the view button panel
    private void addComponentsToViewButtonPane(JPanel viewButtonPane) {
        viewButtonPane.add(viewAvailableLululemonJacketsButton);
        viewButtonPane.add(viewLululemonJacketsButton);
        viewButtonPane.add(Box.createHorizontalStrut(10));
        viewButtonPane.add(saveButton);
        viewButtonPane.add(Box.createHorizontalStrut(5));
        viewButtonPane.add(loadButton);
    }

    // MODIFIES: this
    // EFFECTS: adds all panels to the main frame
    private void addComponentsToMainFrame(JScrollPane listScrollPane, JPanel buttonPane, JPanel viewButtonPane) {
        add(listScrollPane, BorderLayout.CENTER);
        add(buttonPane, BorderLayout.NORTH);
        add(viewButtonPane, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        new MyLululemonJacketClosetGUI();
    }

}
