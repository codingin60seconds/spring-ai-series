# Episode 3: Conversations that remember

▶ **Watch the video:** https://youtu.be/yj-LSODsx-Q <!-- video -->

Models are stateless, so the app has to remember the conversation. This uses the **Session API** that is new
in Spring AI 2.1 (`ChatMemory` is deprecated since 2.1). Sessions are stored in H2, an embedded database, so
there's nothing to install.

## Run it

Needs Java 25 and Ollama with `qwen3.5:9b` (see the [main README](../README.md)).

```bash
./mvnw spring-boot:run
```

## Try it

```bash
# without memory: the second question doesn't know the first
curl -G localhost:8080/ai --data-urlencode "question=My name is Priya and I write Java."
curl -G localhost:8080/ai --data-urlencode "question=What is my name?"

# with a session: one session id per conversation
curl -G localhost:8080/chat/priya --data-urlencode "message=My name is Priya and I write Java."
curl -G localhost:8080/chat/priya --data-urlencode "message=What is my name?"
curl -G localhost:8080/chat/sam --data-urlencode "message=What is my name?"
```

## The code

- [SessionConfig.java](src/main/java/dev/c60/springai/SessionConfig.java): a `ChatClient` with the session advisors; after 20 turns, only the last 10 are kept
- [ConversationController.java](src/main/java/dev/c60/springai/ConversationController.java): `/chat/{sessionId}` picks the session per request
- [ChatController.java](src/main/java/dev/c60/springai/ChatController.java): the endpoint from episode 1, without memory, for comparison
- [pom.xml](pom.xml): `spring-ai-starter-model-session-jdbc` and `h2`
