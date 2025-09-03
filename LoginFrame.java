import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    private DataService dataService;
    private JTextField idField;
    private JPasswordField passwordField;
    
    public LoginFrame(DataService dataService) {
        this.dataService = dataService;
        setupUI();
    }
    
    private void setupUI() {
        setTitle("Login");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        panel.add(new JLabel("ID:"));
        idField = new JTextField();
        panel.add(idField);
        
        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);
        
        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> login());
        panel.add(loginBtn);
        
        JButton registerBtn = new JButton("Register");
        registerBtn.addActionListener(e -> showRegistration());
        panel.add(registerBtn);
        
        add(panel);
        setVisible(true);
    }
    
    private void login() {
        try {
            int id = Integer.parseInt(idField.getText());
            String password = new String(passwordField.getPassword());
            
            User user = dataService.login(id, password);
            if (user != null) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                dispose();
                new MainMenu(dataService, user);
            } else {
                JOptionPane.showMessageDialog(this, "Wrong login");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter numbers only for ID");
        }
    }
    
    private void showRegistration() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        
        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.add(new JLabel("ID:"));
        panel.add(idField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        
        int result = JOptionPane.showConfirmDialog(this, panel, "Register", 
            JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                String password = new String(passwordField.getPassword());
                
                User user = new User(id, name, password);
                if (dataService.addUser(user)) {
                    dataService.saveAllData();
                    JOptionPane.showMessageDialog(this, "User added");
                } else {
                    JOptionPane.showMessageDialog(this, "ID exists");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Enter numbers for ID");
            }
        }
    }
}