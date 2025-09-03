import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        DataService dataService = new DataService();
        SwingUtilities.invokeLater(() -> new LoginFrame(dataService));
    }
}