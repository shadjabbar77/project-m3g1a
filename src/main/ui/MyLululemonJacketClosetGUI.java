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
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import java.util.ArrayList;
import java.awt.image.BufferedImage;

/**
 * Represents the main GUI for the My Lululemon Jacket Closet application.
 * Allows users to add Lululemon Jackets to a closet and view available Lululemon Jackets.
 * GUI implementation code structure credit from model Pet and Shelter GUI: https://claude.ai/chat/eaa76e5c-6a03-4578-ae5e-ebc929bc3521
 */
public class MyLululemonJacketClosetGUI extends JFrame {
    private MyLululemonJacketCloset myLululemonJacketCloset;
    private JPanel lululemonJacketsPanel;
    private JButton addLululemonJacketButton;
    private JButton viewAvailableLululemonJacketsButton;
    private ImageIcon lululemonJacketIcon;
    private static final String dataFile = "./data/myLululemonJacketCloset.dat";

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
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(800, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen  
        
        // Load jacket icon or create a default one
        try {
            lululemonJacketIcon = new ImageIcon("./data/images/lululemonjacket_icon.png");
            // Check if the image was actually loaded
            if (lululemonJacketIcon.getIconWidth() <= 0) {
                throw new Exception("Icon not loaded properly");
            }
        } catch (Exception e) {
            // Create a simple default icon
            BufferedImage defaultImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = defaultImg.createGraphics();
            g2d.setColor(Color.BLUE);
            g2d.fillOval(0, 0, 16, 16);
            g2d.dispose();
            lululemonJacketIcon = new ImageIcon(defaultImg);
        }
        
        
        // Add splash screen
        displaySplashScreen();
        
        // Create panels
        createLululemonJacketsPanel();
        createButtonPanel();
        
        // Add header with closet name
        JLabel headerLabel = new JLabel(myLululemonJacketCloset.getName(), JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setBorder(new EmptyBorder(20, 0, 20, 0));
        add(headerLabel, BorderLayout.NORTH);
        
        refreshLululemonJacketsPanel();
        pack();
        setVisible(true);
    }
    
    // EFFECTS: Displays a splash screen with the application logo
    private void displaySplashScreen() {
        JWindow splashScreen = new JWindow();
        JPanel content = new JPanel(new BorderLayout());
        content.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        
        // Create a logo panel with icon and text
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
        
        content.add(logoPanel, BorderLayout.CENTER);
        splashScreen.setContentPane(content);
        splashScreen.pack();
        splashScreen.setLocationRelativeTo(null);
        splashScreen.setVisible(true);
        
        // Close splash after 2 seconds
        Timer timer = new Timer(2000, e -> splashScreen.dispose());
        timer.setRepeats(false);
        timer.start();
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
        
        addLululemonJacketButton = new JButton("Add New Lululemon Jacket");
        viewAvailableLululemonJacketsButton = new JButton("View Available Lululemon Jackets");
        
        addLululemonJacketButton.addActionListener(new AddLululemonJacketListener());
        viewAvailableLululemonJacketsButton.addActionListener(new ViewAvailableLululemonJacketsListener());
        
        buttonPanel.add(addLululemonJacketButton);
        buttonPanel.add(viewAvailableLululemonJacketsButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    // MODIFIES: this
    // EFFECTS: Refreshes the Lululemon Jackets panel to display current list of Lululemon Jackets
    private void refreshLululemonJacketsPanel() {
        lululemonJacketsPanel.removeAll();
        
        List<LululemonJacket> myLululemonJackets = myLululemonJacketCloset.getLululemonJackets();
        
        if (myLululemonJackets.isEmpty()) {
            JLabel emptyLabel = new JLabel("No Lululemon Jackets in closet", JLabel.CENTER);
            emptyLabel.setFont(new Font("Arial", Font.ITALIC, 14));
            lululemonJacketsPanel.add(emptyLabel);
        } else {
            for (LululemonJacket lululemonJacket : myLululemonJackets) {
                lululemonJacketsPanel.add(createLululemonJacketPanel(lululemonJacket));
            }
        }
        
        lululemonJacketsPanel.revalidate();
        lululemonJacketsPanel.repaint();
    }
    
    // EFFECTS: Creates a panel to display information about a single lululemon jacket
    private JPanel createLululemonJacketPanel(LululemonJacket lululemonJacket) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEtchedBorder());
        
        JLabel iconLabel = new JLabel(lululemonJacketIcon);
        iconLabel.setBorder(new EmptyBorder(5, 10, 5, 10));
        
        JPanel infoPanel = new JPanel(new GridLayout(0, 1));
        infoPanel.add(new JLabel("Color: " + lululemonJacket.getColor()));
        infoPanel.add(new JLabel("Fabric: " + lululemonJacket.getFabric()));
        infoPanel.add(new JLabel("Length: " + lululemonJacket.getLength()));
        
        String statusText = lululemonJacket.getAvailabilityStatus() ? "Available to Wear" : "Not Available"; 
        JLabel statusLabel = new JLabel("Status: " + statusText);
        statusLabel.setForeground(lululemonJacket.getAvailabilityStatus() ? new Color(0, 128, 0) : Color.RED);
        infoPanel.add(statusLabel);
        
        panel.add(iconLabel, BorderLayout.WEST);
        panel.add(infoPanel, BorderLayout.CENTER);
        
        // Add margin between lululemon jacket panels
        panel.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 5, 5, 5),
                BorderFactory.createEtchedBorder()));
        
        return panel;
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
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(dataFile))) {
            myLululemonJacketCloset = (MyLululemonJacketCloset) ois.readObject();
            JOptionPane.showMessageDialog(this, "Data loaded successfully!");
        } catch (IOException | ClassNotFoundException e) {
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
            
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(dataFile))) {
                oos.writeObject(myLululemonJacketCloset);
                JOptionPane.showMessageDialog(this, "Data saved successfully!");
            }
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
            // Show dialog to get lululemon jacket information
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
            
            int result = JOptionPane.showConfirmDialog(
                    MyLululemonJacketClosetGUI.this,
                    inputPanel,
                    "Add New Lululemon Jacket",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);
                    
            if (result == JOptionPane.OK_OPTION) {
                try {
                    String color = colorField.getText().trim();
                    String fabric = fabricField.getText().trim();
                    String length = lengthField.getText().trim();
                    boolean available = availableCheckBox.isSelected();
                    
                    if (color.isEmpty() || fabric.isEmpty() || length.isEmpty()) {
                        throw new IllegalArgumentException("Color and fabric and length cannot be empty");
                    }
                    
                    
                    LululemonJacket newLululemonJacket = new LululemonJacket(color, fabric, length);
                    newLululemonJacket.setAvailabilityStatus(available);
                    myLululemonJacketCloset.addLululemonJacket(newLululemonJacket);
                    
                    refreshLululemonJacketsPanel();
                    
                    // Show success message with Lululemon Jacket icon
                    JLabel successLabel = new JLabel("Lululemon Jacket added successfully!", lululemonJacketIcon, JLabel.CENTER);
                    successLabel.setFont(new Font("Arial", Font.BOLD, 14));
                    JOptionPane.showMessageDialog(
                            MyLululemonJacketClosetGUI.this,
                            successLabel,
                            "Success",
                            JOptionPane.PLAIN_MESSAGE);
                            
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(
                            MyLululemonJacketClosetGUI.this,
                            ex.getMessage(),
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    /**
     * ActionListener for the View Available Lululemon Jackets button.
     */
    private class ViewAvailableLululemonJacketsListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JDialog dialog = new JDialog(MyLululemonJacketClosetGUI.this, "Available Lululemon Jackets", true);
            dialog.setLayout(new BorderLayout());
            
            JPanel availableLululemonJacketsPanel = new JPanel();
            availableLululemonJacketsPanel.setLayout(new BoxLayout(availableLululemonJacketsPanel, BoxLayout.Y_AXIS));
            
            // Get all Lululemon Jackets and filter them in the UI class
            List<LululemonJacket> allLululemonJackets = myLululemonJacketCloset.getLululemonJackets();
            List<LululemonJacket> availableLululemonJackets = new ArrayList<>();
            
            // Filter Lululemon Jackets that are available to wear
            for (LululemonJacket lululemonJacket : allLululemonJackets) {
                if (lululemonJacket.getAvailabilityStatus()) {
                    availableLululemonJackets.add(lululemonJacket);
                }
            }
            
            if (availableLululemonJackets.isEmpty()) {
                JLabel emptyLabel = new JLabel("No Lululemon Jackets Available to Wear", JLabel.CENTER);
                emptyLabel.setFont(new Font("Arial", Font.ITALIC, 14));
                availableLululemonJacketsPanel.add(emptyLabel);
            } else {
                // Add header row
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
                
                // Add each available lululemon jacket
                for (LululemonJacket lululemonJacket : availableLululemonJackets) {
                    availableLululemonJacketsPanel.add(createLululemonJacketPanel(lululemonJacket));
                    
                    // Add a subtle separator between Lululemon Jackets
                    if (availableLululemonJackets.indexOf(lululemonJacket) < availableLululemonJackets.size() - 1) {
                        JSeparator lululemonJacketSeparator = new JSeparator(JSeparator.HORIZONTAL);
                        lululemonJacketSeparator.setPreferredSize(new Dimension(availableLululemonJacketsPanel.getWidth(), 1));
                        lululemonJacketSeparator.setForeground(new Color(230, 230, 230));
                        availableLululemonJacketsPanel.add(lululemonJacketSeparator);
                    }
                }
                
                // Add a summary at the bottom
                JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                JLabel totalLabel = new JLabel("Total Available Lululemon Jackets: " + availableLululemonJackets.size());
                totalLabel.setFont(new Font("Arial", Font.BOLD, 12));
                summaryPanel.add(totalLabel);
                summaryPanel.setBorder(BorderFactory.createEmptyBorder(10, 5, 5, 5));
                
                availableLululemonJacketsPanel.add(new JSeparator(JSeparator.HORIZONTAL));
                availableLululemonJacketsPanel.add(summaryPanel);
            }
            
            JScrollPane scrollPane = new JScrollPane(availableLululemonJacketsPanel);
            scrollPane.setPreferredSize(new Dimension(500, 400));
            
            JButton closeButton = new JButton("Close");
            closeButton.addActionListener(event -> dialog.dispose());
            
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(closeButton);
            
            dialog.add(scrollPane, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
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
