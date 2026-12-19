
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ChatbotGUI extends JFrame {

    Chatbot bot = new Chatbot();

    JTextArea chatArea;
    JTextField inputField;

    JButton sendButton;
    JButton historyButton;

    ChatbotGUI() {

        // Window title
        setTitle("AI Chatbot");

        // Window size
        setSize(500, 500);

        // Close operation
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Window position
        setLocationRelativeTo(null);

        // Chat display area
        chatArea = new JTextArea();

        chatArea.setEditable(false);

        chatArea.setLineWrap(true);

        chatArea.setWrapStyleWord(true);

        chatArea.setText(
            "Bot: Hello! I am your College Assistant Bot.\n"
        );

        // Scroll bar
        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input field
        inputField = new JTextField();

        // Buttons
        sendButton = new JButton("Send");

        historyButton = new JButton("History");

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.add(inputField, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();

        buttonPanel.add(sendButton);

        buttonPanel.add(historyButton);

        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        // Add components to window
        add(scrollPane, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

        // Send button action
        sendButton.addActionListener(e -> sendMessage());

        // Enter key action
        inputField.addActionListener(e -> sendMessage());

        // History button action
        historyButton.addActionListener(e -> showHistory());

        // Save history when closing window
        addWindowListener(new WindowAdapter() {

            public void windowClosing(WindowEvent e) {

                bot.saveChatHistory();

                dispose();
            }
        });

        // Show window
        setVisible(true);
    }

    // Send user message
    void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {

            return;
        }

        chatArea.append("You: " + message + "\n");

        String reply = bot.giveResponse(message);

        chatArea.append("Bot: " + reply + "\n");

        inputField.setText("");
    }

    // Display previous history
    void showHistory() {

        String history = bot.getChatHistory();

        if (history.isEmpty()) {

            chatArea.append("Bot: No chat history available.\n");

        } else {

            chatArea.append("\n===== CHAT HISTORY =====\n");

            chatArea.append(history);

            chatArea.append("========================\n");
        }
    }
}
