import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CoreGUIApp extends JFrame {

    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JPanel navPanel;

    public CoreGUIApp() {
        // Set up the main window
        setTitle("Core GUI Application - Phase 2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null); // Center the window on screen

        // Create the main layout: SplitPane for navigation and content
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(150); // Fixed width for nav panel

        // Navigation panel (left side)
        navPanel = createNavigationPanel();
        splitPane.setLeftComponent(navPanel);

        // Content area with CardLayout for swapping panels
        JPanel contentPanel = new JPanel();
        cardLayout = new CardLayout();
        contentPanel.setLayout(cardLayout);

        // Create placeholder panels for each section
        JPanel dashboardPanel = createPlaceholderPanel("Dashboard");
        JPanel staffPanel = createPlaceholderPanel("Staff");
        JPanel attendancePanel = createPlaceholderPanel("Attendance");
        JPanel eventsPanel = createPlaceholderPanel("Events");

        // Add panels to content area
        contentPanel.add(dashboardPanel, "Dashboard");
        contentPanel.add(staffPanel, "Staff");
        contentPanel.add(attendancePanel, "Attendance");
        contentPanel.add(eventsPanel, "Events");

        splitPane.setRightComponent(contentPanel);

        // Add splitPane to the main frame
        add(splitPane);

        // Start with Dashboard visible
        cardLayout.show(contentPanel, "Dashboard");
    }

    private JPanel createNavigationPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // Vertical layout
        panel.setPreferredSize(new Dimension(150, 0));
        panel.setBackground(new Color(240, 240, 240)); // Light gray background
        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.GRAY)); // Right border

        // Padding
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create buttons for each section
        JButton dashboardBtn = new JButton("Dashboard");
        JButton staffBtn = new JButton("Staff");
        JButton attendanceBtn = new JButton("Attendance");
        JButton eventsBtn = new JButton("Events");

        // Style buttons (green background, white text, bold)
        styleButton(dashboardBtn);
        styleButton(staffBtn);
        styleButton(attendanceBtn);
        styleButton(eventsBtn);

        // Add action listeners to swap panels
        dashboardBtn.addActionListener(e -> cardLayout.show((Container) navPanel.getParent().getParent().getRightComponent(), "Dashboard"));
        staffBtn.addActionListener(e -> cardLayout.show((Container) navPanel.getParent().getParent().getRightComponent(), "Staff"));
        attendanceBtn.addActionListener(e -> cardLayout.show((Container) navPanel.getParent().getParent().getRightComponent(), "Attendance"));
        eventsBtn.addActionListener(e -> cardLayout.show((Container) navPanel.getParent().getParent().getRightComponent(), "Events"));

        // Add buttons to panel with spacing
        panel.add(Box.createVerticalGlue()); // Push buttons to top if needed
        panel.add(dashboardBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(staffBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(attendanceBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(eventsBtn);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(76, 175, 80)); // Green (#4CAF50)
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false); // Remove focus border for cleaner look
        button.setAlignmentX(Component.CENTER_ALIGNMENT); // Center in vertical box
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40)); // Full width, fixed height
    }

    private JPanel createPlaceholderPanel(String sectionName) {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(221, 221, 221), 1)); // Light border
        panel.setLayout(new BorderLayout());

        // Add a label as placeholder, centered
        JLabel label = new JLabel("Placeholder Screen: " + sectionName, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setForeground(new Color(51, 51, 51)); // Dark gray text
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);

        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        // Run on the Event Dispatch Thread (required for Swing)
        SwingUtilities.invokeLater(() -> {
            CoreGUIApp app = new CoreGUIApp();
            app.setVisible(true);
        });
    }
}
