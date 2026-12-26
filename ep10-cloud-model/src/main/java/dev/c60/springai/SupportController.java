package dev.c60.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class SupportController {

    private final ChatClient chatClient;

    SupportController(ChatClient.Builder builder, ToolCallbackProvider mcpTools) {
        this.chatClient = builder
                .defaultSystem("You are a customer support assistant. "
                        + "Always look up orders with the getOrderStatus tool. "
                        + "Never guess order details. Answer in one or two short sentences.")
                .defaultToolCallbacks(mcpTools) // every tool of every connected MCP server
                .build();
    }

    @GetMapping("/support")
    String support(@RequestParam String q) {
        return chatClient.prompt()
                .user(q)
                .call()
                .content();
    }
}
