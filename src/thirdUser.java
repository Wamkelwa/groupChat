
import javax.swing.SwingUtilities;
public class thirdUser {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            main window = new main("User Three");
            window.setVisible(true);
        });
    }
}



