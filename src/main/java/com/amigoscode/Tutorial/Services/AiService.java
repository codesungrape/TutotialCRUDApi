package com.amigoscode.Tutorial.Services;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    // By making the field 'final', we guarantee it will be initialized in the
    // constructor and can never be changed afterwards. This makes our class
    // more robust and thread-safe.
    private final ChatClient chatClient;

    public AiService(ChatClient.Builder builder) {

        chatClient = builder.build();
    }

    /**
     * Sends a prompt to the AI model and returns the content of the response.
     * @param prompt The user's input string.
     * @return The AI's response string.
     */
    public String chat(String prompt) {
        // This is a fluent API chain provided by Spring AI.
        // 1. .prompt(prompt): Creates a request with the given prompt.
        // 2. .call(): Executes the request against the configured AI model.
        // 3. .content(): Extracts the string content from the AI's response.
        return chatClient.prompt(prompt)
                .call()
                .content();
    }
}
