package dev.c60.springai;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
class RagConfig {

    @Bean
    VectorStore vectorStore(EmbeddingModel embeddingModel) {
        return SimpleVectorStore.builder(embeddingModel).build();
    }

    @Bean
    ApplicationRunner loadHandbook(VectorStore vectorStore,
            @Value("classpath:handbook.txt") Resource handbook) {
        return args -> {
            List<Document> documents = new TextReader(handbook).read();
            List<Document> chunks = TokenTextSplitter.builder()
                    .withChunkSize(40)
                    .withMinChunkSizeChars(60)
                    .build()
                    .apply(documents);
            vectorStore.add(chunks);
            System.out.println("Loaded " + chunks.size() + " chunks into the vector store");
        };
    }
}
