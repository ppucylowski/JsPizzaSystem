import javax.swing.*;
import java.awt.*;

public class EmployeeLoginPanel extends JPanel {
    public EmployeeLoginPanel(App mainApp) {
        setLayout(new GridBagLayout());
        setBackground(new Color(245, 245, 220)); // Light tan background

        JLabel label = new JLabel("J's Pizza Employee Login");
        label.setFont(new Font("Times New Roman", Font.BOLD, 20));
        
        JButton goToAdmin = new JButton("Go to Admin Login");
        
        // When clicked, tell the main app to show the "Admin" card
        goToAdmin.addActionListener(e -> mainApp.showScreen("Admin"));

        add(label);
        add(goToAdmin);
    }
}