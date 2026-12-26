package dev.c60.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class HandbookController {

    private final ChatClient chatClient;
    private final ChatClient plainClient;

    HandbookController(ChatClient.Builder builder, ChatModel chatModel, VectorStore vectorStore) {
        this.plainClient = ChatClient.create(chatModel);
        this.chatClient = builder
                .defaultAdvisors(QuestionAnswerAdvisor.builder(vectorStore).build())
                .build();
    }

    @GetMapping("/ask")
    String ask(@RequestParam String question) {
        return chatClient.prompt()
                .user(question)
                .call()
                .content();
    }

    @GetMapping("/ask-plain")
    String askPlain(@RequestParam String question) {
        return plainClient.prompt()
                .user(question)
                .call()
                .content();
    }
}
