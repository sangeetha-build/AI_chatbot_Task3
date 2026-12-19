
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class ChatHistory {

    ArrayList<String> history = new ArrayList<>();

    // Add a message
    void addMessage(String message) {

        history.add(message);
    }

    // Get all chat history
    String getHistory() {

        String allMessages = "";

        for (int i = 0; i < history.size(); i++) {

            allMessages = allMessages + history.get(i) + "\n";
        }

        return allMessages;
    }

    // Save chat history
    void saveHistory() {

        try {

            FileWriter writer = new FileWriter("chat_history.txt");

            for (int i = 0; i < history.size(); i++) {

                writer.write(history.get(i) + "\n");
            }

            writer.close();

            System.out.println("Chat history saved successfully.");

        } catch (IOException e) {

            System.out.println("Error while saving chat history.");
        }
    }

    // Load previous chat history
    void loadHistory() {

        try {

            BufferedReader reader = new BufferedReader(
                new FileReader("chat_history.txt")
            );

            String line;

            while ((line = reader.readLine()) != null) {

                history.add(line);
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("No previous chat history found.");
        }
    }
}
