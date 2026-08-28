package rental;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class RentalSystemGUI {
    private final ArrayList<Vehicle> vehicles = new ArrayList<>();
    private JFrame frame;
    private JTable vehicleTable;
    private DefaultTableModel tableModel;

    public RentalSystemGUI() {
        initializeVehicles();
        setupGUI();
    }

    // Initialize sample vehicles
    private void initializeVehicles() {
        vehicles.add(new Vehicle("101", "Car", "Toyota", "Corolla", 500));
        vehicles.add(new Vehicle("102", "Bike", "Honda", "CBR", 150));
        vehicles.add(new Vehicle("103", "Truck", "Ford", "F-150", 800));
    }

    // Setup the GUI
    private void setupGUI() {
        frame = new JFrame("🚗 Animated Vehicle Rental System");
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Header Label with animation
        JLabel headerLabel = new JLabel("Welcome to the Animated Vehicle Rental System", JLabel.CENTER);
        headerLabel.setFont(new Font("Verdana", Font.BOLD, 22));
        headerLabel.setForeground(new Color(0, 128, 255));
        animateHeader(headerLabel);

        // Table for Displaying Vehicles
        String[] columns = {"ID", "Category", "Brand", "Model", "Price (₹)", "Available"};
        tableModel = new DefaultTableModel(columns, 0);
        vehicleTable = new JTable(tableModel);
        vehicleTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        vehicleTable.setRowHeight(25);
        vehicleTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        vehicleTable.getTableHeader().setBackground(new Color(0, 128, 255));
        vehicleTable.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(vehicleTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Available Vehicles"));

        // Buttons with hover animation
        JButton viewButton = createAnimatedButton("View Available Vehicles", new Color(102, 204, 255));
        JButton rentButton = createAnimatedButton("Rent Vehicle", new Color(102, 255, 153));
        JButton returnButton = createAnimatedButton("Return Vehicle", new Color(255, 102, 102));

        viewButton.addActionListener(e -> showAvailableVehicles());
        rentButton.addActionListener(e -> rentVehicle());
        returnButton.addActionListener(e -> returnVehicle());

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3, 10, 10));
        buttonPanel.add(viewButton);
        buttonPanel.add(rentButton);
        buttonPanel.add(returnButton);

        // Frame Layout
        frame.setLayout(new BorderLayout(10, 10));
        frame.add(headerLabel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    // Create animated button with hover effects
    private JButton createAnimatedButton(String text, Color originalColor) {
        JButton button = new JButton(text);
        button.setBackground(originalColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));

        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(originalColor.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(originalColor);
            }
        });

        return button;
    }

    // Header animation
    private void animateHeader(JLabel headerLabel) {
        Timer timer = new Timer(50, new AbstractAction() {
            private int hue = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                // Gradually change the header color
                headerLabel.setForeground(Color.getHSBColor(hue / 360f, 1f, 1f));
                hue = (hue + 1) % 360; // Keep hue value in 0-360 range
            }
        });
        timer.start();
    }

    // Show available vehicles in the table
    private void showAvailableVehicles() {
        tableModel.setRowCount(0); // Clear existing rows
        for (Vehicle v : vehicles) {
            if (v.isAvailable()) {
                tableModel.addRow(new Object[]{
                        v.getVehicleId(), v.getCategory(), v.getBrand(),
                        v.getModel(), v.getRentalPrice(), "Yes"
                });
            }
        }

        // Table fade-in animation
        Timer fadeTimer = new Timer(10, null);
        fadeTimer.addActionListener(new AbstractAction() {
            private float opacity = 0f;

            @Override
            public void actionPerformed(ActionEvent e) {
                vehicleTable.setForeground(new Color(0, 0, 0, Math.min(1f, opacity)));
                opacity += 0.05f;
                if (opacity >= 1f) {
                    fadeTimer.stop();
                }
            }
        });
        fadeTimer.start();
    }

    // Rent a vehicle
    private void rentVehicle() {
        String vehicleId = JOptionPane.showInputDialog(frame, "Enter Vehicle ID to Rent:");
        if (vehicleId != null) {
            for (Vehicle v : vehicles) {
                if (v.getVehicleId().equals(vehicleId)) {
                    if (v.isAvailable()) {
                        String daysString = JOptionPane.showInputDialog(frame, "Enter Rental Days:");
                        try {
                            int days = Integer.parseInt(daysString);
                            double cost = days * v.getRentalPrice();
                            v.rentVehicle();
                            JOptionPane.showMessageDialog(frame, "Vehicle rented successfully!\nTotal Cost: ₹" + cost);
                            showAvailableVehicles(); // Update table
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(frame, "Invalid input for rental days!");
                        }
                        return;
                    } else {
                        JOptionPane.showMessageDialog(frame, "Vehicle is not available!");
                        return;
                    }
                }
            }
            JOptionPane.showMessageDialog(frame, "Invalid Vehicle ID!");
        }
    }

    // Return a vehicle
    private void returnVehicle() {
        String vehicleId = JOptionPane.showInputDialog(frame, "Enter Vehicle ID to Return:");
        if (vehicleId != null) {
            for (Vehicle v : vehicles) {
                if (v.getVehicleId().equals(vehicleId)) {
                    if (!v.isAvailable()) {
                        v.returnVehicle();
                        JOptionPane.showMessageDialog(frame, "Vehicle returned successfully!");
                        showAvailableVehicles(); // Update table
                        return;
                    } else {
                        JOptionPane.showMessageDialog(frame, "This vehicle is not rented!");
                        return;
                    }
                }
            }
            JOptionPane.showMessageDialog(frame, "Invalid Vehicle ID!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RentalSystemGUI::new);
    }
}
