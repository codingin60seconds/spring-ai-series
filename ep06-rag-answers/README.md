# Episode 6: Answers from your own documents (RAG)

▶ **Watch the video:** https://youtu.be/FiUixtjJN60 <!-- video -->

Retrieval augmented generation: before the model answers, the `QuestionAnswerAdvisor` finds the matching
handbook chunks and puts them in the prompt. Compare it with the same question without RAG.

## Run it

Needs Java 25 and Ollama with `qwen3.5:9b` **and** `mxbai-embed-large` (see the [main README](../README.md)).

```bash
./mvnw spring-boot:run
```

## Try it

```bash
# without RAG: the model guesses
curl -G localhost:8080/ask-plain --data-urlencode "question=How many vacation days do I get?"

# with RAG: answers from the handbook
curl -G localhost:8080/ask --data-urlencode "question=How many vacation days do I get?"
curl -G localhost:8080/ask --data-urlencode "question=Can I deploy on a Friday?"
curl -G localhost:8080/ask --data-urlencode "question=How often are laptops replaced?"

# not in the handbook
curl -G localhost:8080/ask --data-urlencode "question=How many weeks of parental leave do I get?"
```

## The code

- [HandbookController.java](src/main/java/dev/c60/springai/HandbookController.java): `/ask` with the `QuestionAnswerAdvisor`, `/ask-plain` without
- [RagConfig.java](src/main/java/dev/c60/springai/RagConfig.java): the vector store and the handbook loader from episode 5
- [pom.xml](pom.xml): `spring-ai-vector-store-advisor` adds the `QuestionAnswerAdvisor`
