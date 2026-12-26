# Episode 1: Your first AI endpoint

▶ **Watch the video:** https://youtu.be/bPW_CKmUrbU <!-- video -->

A Spring Boot app that answers questions with a local AI model through Spring AI's `ChatClient`:
a plain endpoint, a system prompt that sets the tone, and a streaming endpoint.

## Run it

Needs Java 25 and Ollama with `qwen3.5:9b` (see the [main README](../README.md)).

```bash
./mvnw spring-boot:run
```

## Try it

```bash
curl -G localhost:8080/ai --data-urlencode "question=What is the difference between == and equals() in Java?"

# streaming: words arrive as the model writes them
curl -N -G localhost:8080/ai/stream --data-urlencode "question=What is a Java record?"
```

## The code

- [ChatController.java](src/main/java/dev/c60/springai/ChatController.java): `ChatClient` with a default system prompt, `/ai` and `/ai/stream`
- [application.properties](src/main/resources/application.properties): which Ollama model to use; `think=false` turns off the model's thinking step for short answers
