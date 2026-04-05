package Jaruratcareassignment.Controller;

import Jaruratcareassignment.Model.MessageRequest;
import Jaruratcareassignment.Service.ChatbotService;
import Jaruratcareassignment.Logger.MessageLogger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    @Autowired
    private ChatbotService chatbotService;

    @Autowired
    private MessageLogger messageLogger;

    @PostMapping
    public Map<String, String> receiveMessage(@RequestBody Jaruratcareassignment.Model.MessageRequest request) {

        String userMessage = request.getMessage();

        // Handle null/empty
        if (userMessage == null || userMessage.trim().isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Message cannot be empty");
            return error;
        }

        userMessage = userMessage.trim();

        // Log message
        messageLogger.logMessage(userMessage);

        // Get reply
        String reply = chatbotService.getReply(userMessage);

        // Response
        Map<String, String> response = new HashMap<>();
        response.put("userMessage", userMessage);
        response.put("reply", reply);
        response.put("timestamp", LocalDateTime.now().toString());

        return response;
    }
}