import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu extends JFrame {
    private DataService dataService;
    private User currentUser;
    
    public MainMenu(DataService dataService, User user) {
        this.dataService = dataService;
        this.currentUser = user;
        setupUI();
    }
    
    private void setupUI() {
        setTitle("Main Menu - " + currentUser.getName());
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getName() + "!");
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(welcomeLabel);
        
        JButton viewDataBtn = new JButton("View All Data");
        viewDataBtn.addActionListener(e -> viewAllData());
        panel.add(viewDataBtn);
        
        JButton manageUsersBtn = new JButton("Manage Users");
        manageUsersBtn.addActionListener(e -> showUserManagement());
        panel.add(manageUsersBtn);
        
        JButton manageChoresBtn = new JButton("Manage Chores");
        manageChoresBtn.addActionListener(e -> showChoreManagement());
        panel.add(manageChoresBtn);
        
        JButton manageAssignmentsBtn = new JButton("Manage Assignments");
        manageAssignmentsBtn.addActionListener(e -> showAssignmentManagement());
        panel.add(manageAssignmentsBtn);
        
        JButton saveBtn = new JButton("Save Data");
        saveBtn.addActionListener(e -> {
            dataService.saveAllData();
            JOptionPane.showMessageDialog(this, "Data saved successfully!");
        });
        panel.add(saveBtn);
        
        add(panel);
        setVisible(true);
    }
    
    private void viewAllData() {
        StringBuilder data = new StringBuilder();
        data.append("=== USERS ===\n");
        for (User user : dataService.getUsers()) {
            data.append("ID: ").append(user.getId()).append(", Name: ").append(user.getName()).append("\n");
        }
        
        data.append("\n=== CHORES ===\n");
        for (Chore chore : dataService.getChores()) {
            data.append("ID: ").append(chore.getId()).append(", Title: ").append(chore.getTitle())
               .append(", Payment: $").append(chore.getPayment()).append("\n");
        }
        
        data.append("\n=== ASSIGNMENTS ===\n");
        for (Assignment assignment : dataService.getAssignments()) {
            data.append("ID: ").append(assignment.getId()).append(", Chore ID: ").append(assignment.getChoreId())
               .append(", Worker ID: ").append(assignment.getWorkerId()).append(", Status: ").append(assignment.getStatus()).append("\n");
        }
        
        JTextArea textArea = new JTextArea(data.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        JFrame frame = new JFrame("All Data");
        frame.setSize(500, 400);
        frame.add(scrollPane);
        frame.setVisible(true);
    }
    
    private void showUserManagement() {
        String[] columns = {"ID", "Name"};
        Object[][] data = new Object[dataService.getUsers().size()][2];
        
        for (int i = 0; i < dataService.getUsers().size(); i++) {
            User user = dataService.getUsers().get(i);
            data[i][0] = user.getId();
            data[i][1] = user.getName();
        }
        
        JTable table = new JTable(data, columns);
        JScrollPane scrollPane = new JScrollPane(table);
        
        JFrame frame = new JFrame("User Management");
        frame.setSize(400, 300);
        frame.add(scrollPane);
        frame.setVisible(true);
    }
    
    private void showChoreManagement() {
        JFrame frame = new JFrame("Add Chore");
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField paymentField = new JTextField();
        
        panel.add(new JLabel("Chore ID:"));
        panel.add(idField);
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Payment:"));
        panel.add(paymentField);
        
        JButton addBtn = new JButton("Add Chore");
        addBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String title = titleField.getText();
                double payment = Double.parseDouble(paymentField.getText());
                
                Chore chore = new Chore(id, title, payment);
                if (dataService.addChore(chore)) {
                    JOptionPane.showMessageDialog(frame, "Chore added!");
                    idField.setText("");
                    titleField.setText("");
                    paymentField.setText("");
                } else {
                    JOptionPane.showMessageDialog(frame, "Chore ID already exists!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid numbers!");
            }
        });
        
        panel.add(addBtn);
        frame.add(panel);
        frame.setVisible(true);
    }
    
    private void showAssignmentManagement() {
        JFrame frame = new JFrame("Add Assignment");
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField idField = new JTextField();
        JTextField choreIdField = new JTextField();
        JTextField workerIdField = new JTextField();
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Pending", "In Progress", "Completed"});
        
        panel.add(new JLabel("Assignment ID:"));
        panel.add(idField);
        panel.add(new JLabel("Chore ID:"));
        panel.add(choreIdField);
        panel.add(new JLabel("Worker ID:"));
        panel.add(workerIdField);
        panel.add(new JLabel("Status:"));
        panel.add(statusCombo);
        
        JButton addBtn = new JButton("Add Assignment");
        addBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                int choreId = Integer.parseInt(choreIdField.getText());
                int workerId = Integer.parseInt(workerIdField.getText());
                String status = (String) statusCombo.getSelectedItem();
                
                Assignment assignment = new Assignment(id, choreId, workerId, status);
                if (dataService.addAssignment(assignment)) {
                    JOptionPane.showMessageDialog(frame, "Assignment added!");
                    idField.setText("");
                    choreIdField.setText("");
                    workerIdField.setText("");
                } else {
                    JOptionPane.showMessageDialog(frame, "Assignment ID already exists!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid numbers!");
            }
        });
        
        panel.add(addBtn);
        frame.add(panel);
        frame.setVisible(true);
    }
}