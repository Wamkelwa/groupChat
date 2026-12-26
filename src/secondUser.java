import javax.swing.SwingUtilities;
public class secondUser {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            main window = new main("User Two");
            window.setVisible(true);
        });}
}

