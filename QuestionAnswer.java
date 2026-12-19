
import java.util.ArrayList;

public class QuestionAnswer {

    ArrayList<Intent> intents = new ArrayList<>();

    QuestionAnswer() {

        // Greeting intent
        intents.add(new Intent(
            "Greeting",
            "Hello! How can I help you?"
        ));

        // Java intent
        intents.add(new Intent(
            "Java",
            "Java is a programming language."
        ));

        // OOP intent
        intents.add(new Intent(
            "OOP",
            "OOP means Object-Oriented Programming."
        ));

        // College intent
        intents.add(new Intent(
            "College",
            "A college is an educational institution."
        ));
    }
}
