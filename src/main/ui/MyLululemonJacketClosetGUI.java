package ui;

import model.LululemonJacket;
import model.MyLululemonJacketCloset;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import persistence.JsonReader;
import persistence.JsonWriter;
import java.util.List;
import java.util.ArrayList;
import java.awt.image.BufferedImage;

/**
 * Represents the main GUI for the My Lululemon Jacket Closet application.
 * Allows users to add Lululemon Jackets to a closet and view available Lululemon Jackets.
 * GUI implementation code structure credit from model Pet and Shelter GUI: https://claude.ai/chat/eaa76e5c-6a03-4578-ae5e-ebc929bc3521
 * GUI conversion of Java's built-in serialization to JSON-based persistence code credit: https://claude.ai/chat/53e59768-ba8b-4212-ae24-957c87ec1eea
 * createDefaultIcon method code credit: https://claude.ai/chat/33662c7d-7730-4231-9ea7-0c6910c7a8f3
 */
public class MyLululemonJacketClosetGUI extends JFrame {
    private MyLululemonJacketCloset myLululemonJacketCloset;
    private JPanel lululemonJacketsPanel;
    private JButton addLululemonJacketButton;
    private JButton viewAvailableLululemonJacketsButton;
    private ImageIcon lululemonJacketIcon;
    private static final String dataFile = "./data/myLululemonJacketCloset.json";

    /**
     * Constructs a new MyLululemonJacketClosetGUI.
     */
    public MyLululemonJacketClosetGUI() {
        super("My Lululemon Jacket Closet Management");
        this.myLululemonJacketCloset = new MyLululemonJacketCloset("My Lululemon Jacket Closet");
        
        loadDataOnStartup();
        initializeGraphics();
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveDataOnExit();
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: Initializes the GUI components and layout
    private void initializeGraphics() {
        setupFrameProperties();
        loadJacketIcon();
        displaySplashScreen();
        createLululemonJacketsPanel();
        createButtonPanel();
        addHeaderLabel();
        refreshLululemonJacketsPanel();
        pack();
        setVisible(true);
    }
    
    // MODIFIES: this
    // EFFECTS: Sets up the basic frame properties
    private void setupFrameProperties() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(800, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    
    // MODIFIES: this, lululemonJacketIcon
    // EFFECTS: Loads jacket icon or creates a default one
    private void loadJacketIcon() {
        try {
            lululemonJacketIcon = new ImageIcon("./data/images/lululemonjacket_icon.png");
            if (lululemonJacketIcon.getIconWidth() <= 0) {
                throw new Exception("Icon not loaded properly");
            }
        } catch (Exception e) {
            createDefaultIcon();
        }
    }

    // MODIFIES: lululemonJacketIcon
// EFFECTS: Creates a detailed pink jacket icon when image loading fails
private void createDefaultIcon() {
    BufferedImage defaultImg = createImageCanvas();
    Graphics2D g2d = createGraphicsContext(defaultImg);
    Color[] jacketColors = defineJacketColors();
    
    drawJacketComponents(g2d, jacketColors);
    addJacketDetails(g2d, jacketColors);
    
    g2d.dispose();
    createIconFromImage(defaultImg);
}

// EFFECTS: Creates and returns a blank image canvas
private BufferedImage createImageCanvas() {
    return new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
}

// EFFECTS: Creates and returns a configured graphics context
private Graphics2D createGraphicsContext(BufferedImage image) {
    Graphics2D g2d = image.createGraphics();
    setupRenderingHints(g2d);
    return g2d;
}

// EFFECTS: Sets up rendering hints for better graphics quality
private void setupRenderingHints(Graphics2D g2d) {
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    g2d.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
}

// EFFECTS: Defines and returns an array of colors for the jacket
private Color[] defineJacketColors() {
    Color pinkButton = new Color(255, 105, 180); // Main color
    Color pinkShade = new Color(219, 90, 154);   // Darker shade
    Color pinkHighlight = new Color(255, 150, 200); // Lighter shade
    
    return new Color[]{pinkButton, pinkShade, pinkHighlight};
}

// EFFECTS: Draws all main jacket components
private void drawJacketComponents(Graphics2D g2d, Color[] colors) {
    drawJacketTorso(g2d, colors[0]);
    drawLeftSleeve(g2d, colors[0]);
    drawRightSleeve(g2d, colors[0]);
    drawJacketCollar(g2d, colors[1]);
}

// EFFECTS: Draws the main torso of the jacket
private void drawJacketTorso(Graphics2D g2d, Color mainColor) {
    g2d.setColor(mainColor);
    
    int[] torsoX = {20, 32, 44, 44, 40, 32, 24, 20};
    int[] torsoY = {18, 12, 18, 50, 54, 50, 54, 50};
    g2d.fillPolygon(torsoX, torsoY, torsoX.length);
}

// EFFECTS: Draws the left sleeve of the jacket
private void drawLeftSleeve(Graphics2D g2d, Color mainColor) {
    g2d.setColor(mainColor);
    
    int[] leftSleeveX = {20, 8, 4, 14, 20};
    int[] leftSleeveY = {18, 22, 34, 38, 32};
    g2d.fillPolygon(leftSleeveX, leftSleeveY, leftSleeveX.length);
}

// EFFECTS: Draws the right sleeve of the jacket
private void drawRightSleeve(Graphics2D g2d, Color mainColor) {
    g2d.setColor(mainColor);
    
    int[] rightSleeveX = {44, 56, 60, 50, 44};
    int[] rightSleeveY = {18, 22, 34, 38, 32};
    g2d.fillPolygon(rightSleeveX, rightSleeveY, rightSleeveX.length);
}

// EFFECTS: Draws the collar of the jacket
private void drawJacketCollar(Graphics2D g2d, Color shadeColor) {
    g2d.setColor(shadeColor);
    
    int[] collarX = {20, 32, 44, 36, 32, 28};
    int[] collarY = {18, 12, 18, 22, 20, 22};
    g2d.fillPolygon(collarX, collarY, collarX.length);
}

// EFFECTS: Adds all detailed elements to the jacket
private void addJacketDetails(Graphics2D g2d, Color[] colors) {
    addZipperLine(g2d);
    addZipperPull(g2d);
    addLeftSleeveHighlight(g2d, colors[2]);
    addRightSleeveHighlight(g2d, colors[2]);
    addLeftPocket(g2d, colors[1]);
    addRightPocket(g2d, colors[1]);
    addLogo(g2d);
}

// EFFECTS: Adds the zipper line to the jacket
private void addZipperLine(Graphics2D g2d) {
    g2d.setColor(Color.WHITE);
    g2d.setStroke(new BasicStroke(1.5f));
    g2d.drawLine(32, 20, 32, 50);
}

// EFFECTS: Adds the zipper pull to the jacket
private void addZipperPull(Graphics2D g2d) {
    g2d.setColor(Color.WHITE);
    g2d.fillOval(31, 47, 2, 2);
}

// EFFECTS: Adds highlight detail to left sleeve
private void addLeftSleeveHighlight(Graphics2D g2d, Color highlightColor) {
    g2d.setColor(highlightColor);
    g2d.setStroke(new BasicStroke(1.0f));
    g2d.drawLine(14, 25, 19, 28);
}

// EFFECTS: Adds highlight detail to right sleeve
private void addRightSleeveHighlight(Graphics2D g2d, Color highlightColor) {
    g2d.setColor(highlightColor);
    g2d.setStroke(new BasicStroke(1.0f));
    g2d.drawLine(50, 25, 45, 28);
}

// EFFECTS: Adds left pocket to the jacket
private void addLeftPocket(Graphics2D g2d, Color shadeColor) {
    g2d.setColor(shadeColor);
    g2d.drawRect(24, 35, 6, 7);
}

// EFFECTS: Adds right pocket to the jacket
private void addRightPocket(Graphics2D g2d, Color shadeColor) {
    g2d.setColor(shadeColor);
    g2d.drawRect(34, 35, 6, 7);
}

// EFFECTS: Adds a logo to the jacket
private void addLogo(Graphics2D g2d) {
    g2d.setColor(Color.WHITE);
    g2d.fillOval(30, 25, 4, 4);
}

// EFFECTS: Creates an ImageIcon from the BufferedImage
private void createIconFromImage(BufferedImage image) {
    lululemonJacketIcon = new ImageIcon(image);
}


    
    // MODIFIES: this
    // EFFECTS: Adds the header label to the frame
    private void addHeaderLabel() {
        JLabel headerLabel = new JLabel(myLululemonJacketCloset.getName(), JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setBorder(new EmptyBorder(20, 0, 20, 0));
        add(headerLabel, BorderLayout.NORTH);
    }
    
    // EFFECTS: Displays a splash screen with the application logo
    private void displaySplashScreen() {
        JWindow splashScreen = new JWindow();
        JPanel content = createSplashScreenContent();
        splashScreen.setContentPane(content);
        splashScreen.pack();
        splashScreen.setLocationRelativeTo(null);
        splashScreen.setVisible(true);
        
        // Close splash after 2 seconds
        Timer timer = new Timer(2000, e -> splashScreen.dispose());
        timer.setRepeats(false);
        timer.start();
    }
    
    // EFFECTS: Creates the content panel for the splash screen
    private JPanel createSplashScreenContent() {
        JPanel content = new JPanel(new BorderLayout());
        content.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        
        JPanel logoPanel = createSplashScreenLogoPanel();
        content.add(logoPanel, BorderLayout.CENTER);
        
        return content;
    }
    
    // EFFECTS: Creates the logo panel for the splash screen
    private JPanel createSplashScreenLogoPanel() {
        JPanel logoPanel = new JPanel(new BorderLayout());
        JLabel iconLabel = new JLabel(lululemonJacketIcon);
        iconLabel.setHorizontalAlignment(JLabel.CENTER);
        
        JLabel titleLabel = new JLabel("My Lululemon Jacket Closet Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        logoPanel.add(iconLabel, BorderLayout.CENTER);
        logoPanel.add(titleLabel, BorderLayout.SOUTH);
        logoPanel.setBackground(Color.WHITE);
        logoPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        return logoPanel;
    }

    // MODIFIES: this
    // EFFECTS: Creates the panel that displays all lululemon jackets in the closet
    private void createLululemonJacketsPanel() {
        lululemonJacketsPanel = new JPanel();
        lululemonJacketsPanel.setLayout(new BoxLayout(lululemonJacketsPanel, BoxLayout.Y_AXIS));
        lululemonJacketsPanel.setBorder(BorderFactory.createTitledBorder("Lululemon Jackets in My Closet"));
        
        JScrollPane scrollPane = new JScrollPane(lululemonJacketsPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        
        add(scrollPane, BorderLayout.CENTER);
    }
    
    // MODIFIES: this
    // EFFECTS: Creates the panel with action buttons
    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        
        createButtons();
        addButtonListeners();
        
        buttonPanel.add(addLululemonJacketButton);
        buttonPanel.add(viewAvailableLululemonJacketsButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    // MODIFIES: this
    // EFFECTS: Creates the buttons for the button panel
    private void createButtons() {
        addLululemonJacketButton = new JButton("Add New Lululemon Jacket");
        viewAvailableLululemonJacketsButton = new JButton("View Available Lululemon Jackets");
    }
    
    // MODIFIES: this
    // EFFECTS: Adds action listeners to the buttons
    private void addButtonListeners() {
        addLululemonJacketButton.addActionListener(new AddLululemonJacketListener());
        viewAvailableLululemonJacketsButton.addActionListener(new ViewAvailableLululemonJacketsListener());
    }
    
    // MODIFIES: this
    // EFFECTS: Refreshes the Lululemon Jackets panel to display current list of Lululemon Jackets
    private void refreshLululemonJacketsPanel() {
        lululemonJacketsPanel.removeAll();
        
        List<LululemonJacket> myLululemonJackets = myLululemonJacketCloset.getLululemonJackets();
        
        if (myLululemonJackets.isEmpty()) {
            addEmptyClosetLabel();
        } else {
            addLululemonJacketPanels(myLululemonJackets);
        }
        
        lululemonJacketsPanel.revalidate();
        lululemonJacketsPanel.repaint();
    }
    
    // MODIFIES: lululemonJacketsPanel
    // EFFECTS: Adds an "empty closet" label to the panel
    private void addEmptyClosetLabel() {
        JLabel emptyLabel = new JLabel("No Lululemon Jackets in closet", JLabel.CENTER);
        emptyLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        lululemonJacketsPanel.add(emptyLabel);
    }
    
    // MODIFIES: lululemonJacketsPanel
    // EFFECTS: Adds panels for each lululemon jacket to the main panel
    private void addLululemonJacketPanels(List<LululemonJacket> jackets) {
        for (LululemonJacket lululemonJacket : jackets) {
            lululemonJacketsPanel.add(createLululemonJacketPanel(lululemonJacket));
        }
    }
    
    // EFFECTS: Creates a panel to display information about a single lululemon jacket
    private JPanel createLululemonJacketPanel(LululemonJacket lululemonJacket) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEtchedBorder());
        
        JLabel iconLabel = createJacketIconLabel();
        JPanel infoPanel = createJacketInfoPanel(lululemonJacket);
        
        panel.add(iconLabel, BorderLayout.WEST);
        panel.add(infoPanel, BorderLayout.CENTER);
        
        // Add margin between lululemon jacket panels
        panel.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 5, 5, 5),
                BorderFactory.createEtchedBorder()));
        
        return panel;
    }
    
    // EFFECTS: Creates an icon label for a jacket panel
    private JLabel createJacketIconLabel() {
        JLabel iconLabel = new JLabel(lululemonJacketIcon);
        iconLabel.setBorder(new EmptyBorder(5, 10, 5, 10));
        return iconLabel;
    }
    
    // EFFECTS: Creates an info panel for a jacket panel with all jacket details
    private JPanel createJacketInfoPanel(LululemonJacket jacket) {
        JPanel infoPanel = new JPanel(new GridLayout(0, 1));
        infoPanel.add(new JLabel("Color: " + jacket.getColor()));
        infoPanel.add(new JLabel("Fabric: " + jacket.getFabric()));
        infoPanel.add(new JLabel("Length: " + jacket.getLength()));
        
        String statusText = jacket.getAvailabilityStatus() ? "Available to Wear" : "Not Available"; 
        JLabel statusLabel = new JLabel("Status: " + statusText);
        statusLabel.setForeground(jacket.getAvailabilityStatus() ? new Color(0, 128, 0) : Color.RED);
        infoPanel.add(statusLabel);
        
        return infoPanel;
    }
    
    // MODIFIES: this
    // EFFECTS: Loads closet data from file if user chooses to do so
    private void loadDataOnStartup() {
        File file = new File(dataFile);
        if (file.exists()) {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Would you like to load your previous closet data?",
                    "Load Data",
                    JOptionPane.YES_NO_OPTION);
                    
            if (choice == JOptionPane.YES_OPTION) {
                loadData();
            }
        }
    }
    
    // EFFECTS: Prompts user to save data when exiting the application
    private void saveDataOnExit() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Would you like to save your closet data before exiting?",
                "Save Data",
                JOptionPane.YES_NO_OPTION);
                
        if (choice == JOptionPane.YES_OPTION) {
            saveData();
        }
        
        dispose();
    }
    
    // MODIFIES: this
    // EFFECTS: Loads closet data from file
    private void loadData() {
        try {
            JsonReader reader = new JsonReader(dataFile);
            myLululemonJacketCloset = reader.read();
            JOptionPane.showMessageDialog(this, "Data loaded successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading data: " + e.getMessage(),
                    "Load Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // EFFECTS: Saves closet data to file
    private void saveData() {
        try {
            File directory = new File("./data");
            if (!directory.exists()) {
                directory.mkdirs();
            }
            
            JsonWriter writer = new JsonWriter(dataFile);
            writer.open();
            writer.write(myLululemonJacketCloset);
            writer.close();
            JOptionPane.showMessageDialog(this, "Data saved successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error saving data: " + e.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * ActionListener for the Add Lululemon Jacket button.
     */
    private class AddLululemonJacketListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JPanel inputPanel = createAddJacketInputPanel();
            showAddJacketDialog(inputPanel);
        }
        
        // EFFECTS: Creates the input panel for adding a new jacket
        private JPanel createAddJacketInputPanel() {
            JTextField colorField = new JTextField();
            JTextField fabricField = new JTextField();
            JTextField lengthField = new JTextField();
            JCheckBox availableCheckBox = new JCheckBox("Available to Wear", true);
            
            JPanel inputPanel = new JPanel(new GridLayout(0, 2, 5, 5));
            inputPanel.add(new JLabel("Color:"));
            inputPanel.add(colorField);
            inputPanel.add(new JLabel("Fabric:"));
            inputPanel.add(fabricField);
            inputPanel.add(new JLabel("Length:"));
            inputPanel.add(lengthField);
            inputPanel.add(new JLabel("Status:"));
            inputPanel.add(availableCheckBox);
            
            // Store fields as panel properties for later access
            inputPanel.putClientProperty("colorField", colorField);
            inputPanel.putClientProperty("fabricField", fabricField);
            inputPanel.putClientProperty("lengthField", lengthField);
            inputPanel.putClientProperty("availableCheckBox", availableCheckBox);
            
            return inputPanel;
        }
        
        // EFFECTS: Shows the dialog for adding a new jacket and processes the input
        private void showAddJacketDialog(JPanel inputPanel) {
            int result = JOptionPane.showConfirmDialog(
                    MyLululemonJacketClosetGUI.this,
                    inputPanel,
                    "Add New Lululemon Jacket",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);
                    
            if (result == JOptionPane.OK_OPTION) {
                processAddJacketInput(inputPanel);
            }
        }
        
        // MODIFIES: myLululemonJacketCloset
        // EFFECTS: Processes input from the add jacket dialog and adds a new jacket if valid
        private void processAddJacketInput(JPanel inputPanel) {
            try {
                JTextField colorField = (JTextField) inputPanel.getClientProperty("colorField");
                JTextField fabricField = (JTextField) inputPanel.getClientProperty("fabricField");
                JTextField lengthField = (JTextField) inputPanel.getClientProperty("lengthField");
                JCheckBox availableCheckBox = (JCheckBox) inputPanel.getClientProperty("availableCheckBox");
                
                String color = colorField.getText().trim();
                String fabric = fabricField.getText().trim();
                String length = lengthField.getText().trim();
                boolean available = availableCheckBox.isSelected();
                
                validateJacketInput(color, fabric, length);
                addNewJacket(color, fabric, length, available);
                
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                        MyLululemonJacketClosetGUI.this,
                        ex.getMessage(),
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
        
        // EFFECTS: Validates the jacket input fields
        private void validateJacketInput(String color, String fabric, String length) {
            if (color.isEmpty() || fabric.isEmpty() || length.isEmpty()) {
                throw new IllegalArgumentException("Color and fabric and length cannot be empty");
            }
        }
        
        // MODIFIES: myLululemonJacketCloset
        // EFFECTS: Creates and adds a new jacket to the closet
        private void addNewJacket(String color, String fabric, String length, boolean available) {
            LululemonJacket newLululemonJacket = new LululemonJacket(color, fabric, length);
            newLululemonJacket.setAvailabilityStatus(available);
            myLululemonJacketCloset.addLululemonJacket(newLululemonJacket);
            
            refreshLululemonJacketsPanel();
            showSuccessMessage();
        }
        
        // EFFECTS: Shows a success message after adding a jacket
        private void showSuccessMessage() {
            JLabel successLabel = new JLabel("Lululemon Jacket added successfully!", 
                                           lululemonJacketIcon, JLabel.CENTER);
            successLabel.setFont(new Font("Arial", Font.BOLD, 14));
            JOptionPane.showMessageDialog(
                    MyLululemonJacketClosetGUI.this,
                    successLabel,
                    "Success",
                    JOptionPane.PLAIN_MESSAGE);
        }
    }
    
    /**
     * ActionListener for the View Available Lululemon Jackets button.
     */
    private class ViewAvailableLululemonJacketsListener implements ActionListener {
        private JDialog dialog;
        private JPanel availableLululemonJacketsPanel;
        private List<LululemonJacket> availableLululemonJackets;
        
        @Override
        public void actionPerformed(ActionEvent e) {
            createDialogAndPanel();
            populateAvailableJacketsPanel();
            addDialogComponents();
            showDialog();
        }
        
        // MODIFIES: this
        // EFFECTS: Creates the dialog and panel for displaying available jackets
        private void createDialogAndPanel() {
            dialog = new JDialog(MyLululemonJacketClosetGUI.this, "Available Lululemon Jackets", true);
            dialog.setLayout(new BorderLayout());
            
            availableLululemonJacketsPanel = new JPanel();
            availableLululemonJacketsPanel.setLayout(new BoxLayout(availableLululemonJacketsPanel, BoxLayout.Y_AXIS));
            
            // Get available jackets
            List<LululemonJacket> allLululemonJackets = myLululemonJacketCloset.getLululemonJackets();
            availableLululemonJackets = filterAvailableJackets(allLululemonJackets);
        }
        
        // EFFECTS: Filters out available jackets from all jackets
        private List<LululemonJacket> filterAvailableJackets(List<LululemonJacket> allJackets) {
            List<LululemonJacket> available = new ArrayList<>();
            for (LululemonJacket lululemonJacket : allJackets) {
                if (lululemonJacket.getAvailabilityStatus()) {
                    available.add(lululemonJacket);
                }
            }
            return available;
        }
        
        // MODIFIES: availableLululemonJacketsPanel
        // EFFECTS: Populates the panel with available jackets or an empty message
        private void populateAvailableJacketsPanel() {
            if (availableLululemonJackets.isEmpty()) {
                addEmptyAvailableMessage();
            } else {
                addHeaderRow();
                addAvailableJackets();
                addSummaryRow();
            }
        }
        
        // MODIFIES: availableLululemonJacketsPanel
        // EFFECTS: Adds a message when no jackets are available
        private void addEmptyAvailableMessage() {
            JLabel emptyLabel = new JLabel("No Lululemon Jackets Available to Wear", JLabel.CENTER);
            emptyLabel.setFont(new Font("Arial", Font.ITALIC, 14));
            availableLululemonJacketsPanel.add(emptyLabel);
        }
        
        // MODIFIES: availableLululemonJacketsPanel
        // EFFECTS: Adds a header row to the available jackets panel
        private void addHeaderRow() {
            JPanel headerPanel = new JPanel(new GridLayout(1, 4));
            headerPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            
            JLabel colorHeader = new JLabel("Color");
            JLabel fabricHeader = new JLabel("Fabric");
            JLabel lengthHeader = new JLabel("Length");
            JLabel availabilityStatusHeader = new JLabel("Availability Status");
            
            colorHeader.setFont(new Font("Arial", Font.BOLD, 14));
            fabricHeader.setFont(new Font("Arial", Font.BOLD, 14));
            lengthHeader.setFont(new Font("Arial", Font.BOLD, 14));
            availabilityStatusHeader.setFont(new Font("Arial", Font.BOLD, 14));
            
            headerPanel.add(colorHeader);
            headerPanel.add(fabricHeader);
            headerPanel.add(lengthHeader);
            headerPanel.add(availabilityStatusHeader);
            
            availableLululemonJacketsPanel.add(headerPanel);
            availableLululemonJacketsPanel.add(new JSeparator(JSeparator.HORIZONTAL));
        }
        
        // MODIFIES: availableLululemonJacketsPanel
        // EFFECTS: Adds all available jackets to the panel
        private void addAvailableJackets() {
            for (LululemonJacket lululemonJacket : availableLululemonJackets) {
                availableLululemonJacketsPanel.add(createLululemonJacketPanel(lululemonJacket));
                
                // Add a subtle separator between Lululemon Jackets
                if (availableLululemonJackets.indexOf(lululemonJacket) < availableLululemonJackets.size() - 1) {
                    addJacketSeparator();
                }
            }
        }
        
        // MODIFIES: availableLululemonJacketsPanel
        // EFFECTS: Adds a separator between jacket entries
        private void addJacketSeparator() {
            JSeparator lululemonJacketSeparator = new JSeparator(JSeparator.HORIZONTAL);
            lululemonJacketSeparator.setPreferredSize(new Dimension(availableLululemonJacketsPanel.getWidth(), 1));
            lululemonJacketSeparator.setForeground(new Color(230, 230, 230));
            availableLululemonJacketsPanel.add(lululemonJacketSeparator);
        }
        
        // MODIFIES: availableLululemonJacketsPanel
        // EFFECTS: Adds a summary row to the bottom of the panel
        private void addSummaryRow() {
            JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JLabel totalLabel = new JLabel("Total Available Lululemon Jackets: " + availableLululemonJackets.size());
            totalLabel.setFont(new Font("Arial", Font.BOLD, 12));
            summaryPanel.add(totalLabel);
            summaryPanel.setBorder(BorderFactory.createEmptyBorder(10, 5, 5, 5));
            
            availableLululemonJacketsPanel.add(new JSeparator(JSeparator.HORIZONTAL));
            availableLululemonJacketsPanel.add(summaryPanel);
        }
        
        // MODIFIES: dialog
        // EFFECTS: Adds components to the dialog
        private void addDialogComponents() {
            JScrollPane scrollPane = new JScrollPane(availableLululemonJacketsPanel);
            scrollPane.setPreferredSize(new Dimension(500, 400));
            
            JButton closeButton = new JButton("Close");
            closeButton.addActionListener(event -> dialog.dispose());
            
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(closeButton);
            
            dialog.add(scrollPane, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
        }
        
        // EFFECTS: Shows the dialog
        private void showDialog() {
            dialog.pack();
            dialog.setLocationRelativeTo(MyLululemonJacketClosetGUI.this);
            dialog.setVisible(true);
        }
    }
    
    /**
     * Main method to start the application.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MyLululemonJacketClosetGUI());
    }
}