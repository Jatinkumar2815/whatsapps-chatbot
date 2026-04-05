package Jaruratcareassignment.Service;

import org.springframework.stereotype.Service;

@Service
public class ChatbotService {

    public String getReply(String userMessage) {

        if (userMessage == null) {
            return "Invalid message";
        }

        String msg = userMessage.trim().toLowerCase();

        switch (msg) {
            case "hi":
                return "Hello";
            case "bye":
                return "Goodbye";
            case "help":
                return "Available commands: Hi, Bye, Help";
            case "thanks":
                return "You're welcome!";
            default:
                return "Sorry, I didn't understand that.";
        }
    }
}