import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AIChatbot extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;

    public AIChatbot() {

        setTitle("AI Chatbot Assistant");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
            "AI CHATBOT ASSISTANT", JLabel.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(
            15, 5, 15, 5));

        add(heading, BorderLayout.NORTH);

        // Chat display
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));

        sendButton = new JButton("Send");
        clearButton = new JButton("Clear Chat");

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(sendButton);
        buttons.add(clearButton);

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(buttons, BorderLayout.EAST);

        add(inputPanel, BorderLayout.SOUTH);

        // Welcome message
        chatArea.append(
            "Bot: Hello! Welcome to AI Chatbot.\n");
        chatArea.append(
            "Bot: Ask me anything about Java, technology or internships.\n\n");

        // Button actions
        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        clearButton.addActionListener(e -> {
            chatArea.setText("Bot: Chat cleared! How can I help you?\n\n");
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Send message
    private void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        String response = getBotResponse(message);

        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");

        chatArea.setCaretPosition(
            chatArea.getDocument().getLength());
    }

    // Chatbot response processing
    private String getBotResponse(String message) {

        String text = message.toLowerCase()
            .replaceAll("[^a-z0-9\\s]", " ")
            .replaceAll("\\s+", " ")
            .trim();

        if (text.matches(".*\\b(hi|hello|hey)\\b.*")) {
            return "Hello! Nice to meet you. How can I help you?";
        }

        else if (text.contains("your name")) {
            return "I am your AI Chatbot Assistant.";
        }

        else if (text.contains("how are you")) {
            return "I am doing great! Thank you for asking.";
        }

        else if (text.contains("java")) {
            return "Java is an object-oriented programming language.";
        }

        else if (text.contains("python")) {
            return "Python is a popular programming language.";
        }

        else if (text.contains("technology")) {
            return "Technology helps people solve problems and improve daily life.";
        }

        else if (text.contains("internship")) {
            return "An internship provides practical experience and professional skills.";
        }

        else if (text.contains("skills")) {
            return "Important skills include communication, teamwork, Java and problem-solving.";
        }

        else if (text.contains("college")) {
            return "College is a place to learn knowledge, develop skills and build your career.";
        }

        else if (text.contains("help")) {
            return "I can answer questions about Java, Python, technology, college and internships.";
        }

        else if (text.contains("thank")) {
            return "You're welcome! Happy to help you.";
        }

        else if (text.matches(".*\\b(bye|goodbye)\\b.*")) {
            return "Goodbye! Have a wonderful day.";
        }

        else {
            return "Sorry, I don't understand. Please try another question.";
        }
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new AIChatbot();
        });
    }
}
