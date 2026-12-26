import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class main extends JFrame {

    private static final String HOST = "127.0.0.1";
    private static final int PORT = 6001;

    private final String username;

    private JTextArea chatArea;
    private JTextField messageField;

    private PrintWriter writer;
    private Socket socket;

    public main(String username) {
        this.username = username;

        setTitle("Group Chat - " + username);
        setSize(460, 620);
        setMinimumSize(new Dimension(360, 450));
        setLocationByPlatform(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        buildInterface();
        connectToServer();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                closeConnection();
            }
        });
    }

    private void buildInterface() {

        JPanel header = new JPanel(new BorderLayout(10, 0));
        header.setBackground(new Color(0, 105, 91));
        header.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JLabel title = new JLabel(username);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel subtitle = new JLabel("Group Chat");
        subtitle.setForeground(new Color(232, 41, 253));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 11));

        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);
        heading.add(title, BorderLayout.CENTER);
        heading.add(subtitle, BorderLayout.SOUTH);

        header.add(heading, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        chatArea.setBackground(new Color(255, 255, 255));
        chatArea.setBorder(
                BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        add(scrollPane, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(8, 0));
        bottom.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));

        messageField = new JTextField();
        messageField.setFont(new Font("Arial", Font.PLAIN, 14));

        messageField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(9, 9, 9, 9)));

        JButton sendButton = new JButton("Send");
        sendButton.setForeground(Color.WHITE);
        sendButton.setBackground(new Color(95, 225, 9));
        sendButton.setFocusPainted(false);

        sendButton.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());

        bottom.add(messageField, BorderLayout.CENTER);
        bottom.add(sendButton, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);
    }

    private void connectToServer() {

        try {
            socket = new Socket(HOST, PORT);

            writer = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            writer.println(username);

            appendMessage("You are now connected.");

            Thread messageThread = new Thread(() -> {

                try {
                    String message;

                    while ((message = reader.readLine()) != null) {
                        String receivedMessage = message;

                        SwingUtilities.invokeLater(
                                () -> appendMessage(receivedMessage));
                    }

                } catch (IOException e) {
                    SwingUtilities.invokeLater(
                            () -> appendMessage("Server connection closed."));
                }
            });

            messageThread.setDaemon(true);
            messageThread.start();

        } catch (IOException e) {
            appendMessage("Could not connect to the server.");
            appendMessage(e.getMessage());
        }
    }

    private void sendMessage() {

        String message = messageField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        if (writer == null) {
            appendMessage("Not connected to the server.");
            return;
        }

        writer.println(message);

        appendMessage("Me: " + message);

        messageField.setText("");
    }

    private void appendMessage(String message) {

        chatArea.append(message + "\n\n");

        chatArea.setCaretPosition(
                chatArea.getDocument().getLength());
    }

    private void closeConnection() {

        try {
            if (writer != null) {
                writer.println("/quit");
            }

            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            System.out.println("Error closing connection.");
        }
    }
}
