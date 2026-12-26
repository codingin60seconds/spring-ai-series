package dev.c60.springai;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
class ReviewController {

    private final ChatClient chatClient;

    ReviewController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("You are a strict Java code reviewer.")
                .build();
    }

    @PostMapping("/review")
    CodeReview review(@RequestBody String code) {
        return chatClient.prompt()
                .user("Review this Java code:\n" + code)
                .call()
                .entity(CodeReview.class);
    }

    @PostMapping("/orders")
    List<OrderLine> orders(@RequestBody String email) {
        return chatClient.prompt()
                .system("You extract data from text. Use only what the text says.")
                .user("Extract every order line from this email:\n" + email)
                .call()
                .entity(new ParameterizedTypeReference<List<OrderLine>>() {},
                        spec -> spec.validateSchema());
    }
}
