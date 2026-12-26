# Episode 5: Embeddings and a vector store

▶ **Watch the video:** https://youtu.be/GJvF_V4IrQU <!-- video -->

Turn text into embeddings (lists of numbers), compare two sentences by meaning, and search a small
handbook by meaning with an in-memory vector store. This is part 1 of RAG; part 2 is [episode 6](../ep06-rag-answers).

## Run it

Needs Java 25 and Ollama with `qwen3.5:9b` **and** `mxbai-embed-large` (see the [main README](../README.md)).

```bash
ollama pull mxbai-embed-large
./mvnw spring-boot:run
```

At startup the app splits [handbook.txt](src/main/resources/handbook.txt) (a made-up company handbook)
into chunks and stores them in the vector store.

## Try it

```bash
curl -G localhost:8080/embed --data-urlencode "text=Spring AI makes Java apps smarter"

curl -G localhost:8080/similarity --data-urlencode "a=How do I undo my last Git commit?" --data-urlencode "b=Revert the most recent commit in Git"
curl -G localhost:8080/similarity --data-urlencode "a=How do I undo my last Git commit?" --data-urlencode "b=What is the best pizza in Naples?"

curl -G localhost:8080/search --data-urlencode "query=How much time off do I get?"
curl -G localhost:8080/search --data-urlencode "query=Can I ship code on a Friday?"
```

## The code

- [EmbeddingController.java](src/main/java/dev/c60/springai/EmbeddingController.java): `/embed` and `/similarity` (cosine similarity)
- [RagConfig.java](src/main/java/dev/c60/springai/RagConfig.java): a `SimpleVectorStore`, loaded with the handbook at startup
- [SearchController.java](src/main/java/dev/c60/springai/SearchController.java): `/search` returns the 2 closest chunks with their scores
