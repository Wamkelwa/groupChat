import javax.swing.SwingUtilities;
public class fourthUser {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            main window = new main("User Four");
            window.setVisible(true);
        });
    }
}

