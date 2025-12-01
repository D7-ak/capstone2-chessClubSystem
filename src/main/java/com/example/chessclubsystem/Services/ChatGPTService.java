package com.example.chessclubsystem.Services;



import lombok.RequiredArgsConstructor;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;

@Service
@RequiredArgsConstructor
public class ChatGPTService {
    private final OpenAiChatModel chatModel;

    public String askChatGPT(String promptText) {

        try {
            UserMessage message = new UserMessage(promptText);
            Prompt prompt = new Prompt(message);
            return chatModel.call(prompt).getResult().getOutput().getText();

        } catch (Exception e) {
            return "AI Error: " + e.getMessage();
        }
    }
}