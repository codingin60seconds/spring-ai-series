package dev.c60.springai;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.model.tool.ToolCallDecisions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class AssistantController {

    private final ChatClient chatClient;

    AssistantController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/assistant")
    String assistant(@RequestParam String message) {
        ChatResponse reply = chatClient.prompt()
                .user(message)
                .tools(new DateTimeTools())
                .call()
                .chatResponse();

        List<String> waiting = ToolCallDecisions.awaitingDecision(reply);
        if (!waiting.isEmpty()) {
            var call = reply.getResult().getOutput().getToolCalls().get(0);
            return "Waiting for your approval: " + call.name() + " " + call.arguments();
        }
        return reply.getResult().getOutput().getText();
    }
}
