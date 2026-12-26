import javax.swing.SwingUtilities;

public class firstUser {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            main window = new main("User One");
            window.setVisible(true);});
    }
}

