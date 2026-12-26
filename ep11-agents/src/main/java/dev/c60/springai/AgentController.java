package dev.c60.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class AgentController {

    private final ChatClient agent;

    AgentController(ChatClient.Builder builder, ToolCallbackProvider mcpTools) {
        this.agent = builder
                .defaultSystem("You are a support agent. Use the tools to complete the task. "
                        + "Look up every order with getOrderStatus before you act. Never guess. "
                        + "When you are done, give a short summary.")
                .defaultToolCallbacks(mcpTools)       // remote: the orders MCP server
                .defaultTools(new TicketTools())      // local: open support tickets
                .build();
    }

    @GetMapping("/agent")
    String run(@RequestParam String task) {
        return agent.prompt()
                .user(task)
                .call()
                .content();
    }
}
