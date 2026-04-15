import javax.swing.*;
import java.awt.*;

public class AdminLoginPanel extends JPanel {
    public AdminLoginPanel(App mainApp) {
        setLayout(new GridBagLayout());
        setBackground(new Color(255, 140, 0)); // Orange background for Admin

        JLabel label = new JLabel("Admin Login");
        label.setFont(new Font("Times New Roman", Font.BOLD, 20));
        label.setForeground(Color.WHITE);

        JButton goToEmployee = new JButton("Go to Employee Login");
        
        // When clicked, tell the main app to show the "Employee" card
        goToEmployee.addActionListener(e -> mainApp.showScreen("Employee"));

        add(label);
        add(goToEmployee);
    }
}