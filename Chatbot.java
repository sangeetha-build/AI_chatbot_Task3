
public class Chatbot {

    QuestionAnswer qa = new QuestionAnswer();

    ChatHistory chatHistory = new ChatHistory();

    // Constructor
    Chatbot() {

        chatHistory.loadHistory();
    }

    // NLP preprocessing
    String preprocessMessage(String message) {

        message = message.toLowerCase();

        message = message.trim();

        message = message.replaceAll("[^a-z0-9 ]", "");

        message = message.replaceAll("\\s+", " ");

        return message;
    }

    // Generate response
    String giveResponse(String message) {

        String cleanMessage = preprocessMessage(message);

        chatHistory.addMessage("You: " + message);

        String answer = "Sorry, I don't understand that question.";

        // Exit condition
        if (cleanMessage.equals("bye")) {

            answer = "Goodbye! Have a nice day.";

        }

        // Greeting intent
        else if (
            cleanMessage.equals("hello") ||
            cleanMessage.equals("hi") ||
            cleanMessage.equals("hey") ||
            cleanMessage.equals("good morning")
        ) {

            answer = qa.intents.get(0).response;

        }

        // Java intent
        else if (cleanMessage.contains("java")) {

            answer = qa.intents.get(1).response;

        }

        // OOP intent
        else if (
            cleanMessage.contains("oop") ||
            cleanMessage.contains("object oriented programming")
        ) {

            answer = qa.intents.get(2).response;

        }

        // College intent
        else if (cleanMessage.contains("college")) {

            answer = qa.intents.get(3).response;
        }

        chatHistory.addMessage("Bot: " + answer);

        return answer;
    }

    // Get chat history
    String getChatHistory() {

        return chatHistory.getHistory();
    }

    // Save chat history
    void saveChatHistory() {

        chatHistory.saveHistory();
    }
}
