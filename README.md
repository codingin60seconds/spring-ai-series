# Spring AI 2.1 for Java developers

Code for the **Coding in 60 Seconds** Spring AI series. Every folder is a complete Spring Boot project
for one episode, with the code exactly as it is at the end of that video. Each one runs on its own.

| # | Episode | Code |
|---|---|---|
| 1 | Your first AI endpoint: Spring Boot + ChatClient | [ep01-first-ai-endpoint](ep01-first-ai-endpoint) |
| 2 | Structured output: AI answers as Java records | [ep02-structured-output](ep02-structured-output) |
| 3 | Chat memory with the new Session API | [ep03-chat-memory](ep03-chat-memory) |
| 4 | Tool calling + tool call confirmation | [ep04-tool-calling](ep04-tool-calling) |
| 5 | RAG part 1: embeddings and a vector store | [ep05-embeddings-vector-store](ep05-embeddings-vector-store) |
| 6 | RAG part 2: answers from your own documents | [ep06-rag-answers](ep06-rag-answers) |
| 7 | Advisors: logging, timing, a guardrail | [ep07-advisors](ep07-advisors) |
| 8 | MCP server and client | [ep08-mcp](ep08-mcp) + [orders-mcp-server](orders-mcp-server) |
| 9 | Observability: metrics for model calls, tool calls, tokens | [ep09-observability](ep09-observability) |
| 10 | Switch to a cloud model (Groq) | [ep10-cloud-model](ep10-cloud-model) |
| 11 | Agents: the finale | [ep11-agents](ep11-agents) |

## Versions

Spring Boot 4.2.1, Spring AI 2.1.1, Java 25. The AI model runs locally with [Ollama](https://ollama.com),
so you don't need an account or an API key (except in episode 10, which uses Groq's free tier).

## What you need

1. **Java 25** (any JDK distribution, for example Eclipse Temurin). Maven isn't needed: each project includes the Maven wrapper.
2. **Ollama** with the models:
   ```bash
   ollama pull qwen3.5:9b          # chat model, all episodes
   ollama pull mxbai-embed-large   # embedding model, episodes 5 and 6
   ```
   On a laptop with little memory, `qwen3.5:4b` also works; change `spring.ai.ollama.chat.model` in
   `application.properties`. Smaller models make more mistakes.

## Run an episode

```bash
cd ep01-first-ai-endpoint
./mvnw spring-boot:run          # Windows: mvnw.cmd spring-boot:run
```

Then try the `curl` commands from that episode's README. The app listens on `localhost:8080`.

On Windows, run the commands in Git Bash, or type `curl.exe` in PowerShell (`curl` there means something else).

Episodes 8 to 11 also need the [orders MCP server](orders-mcp-server) running in a second terminal.

## A note on AI answers

Your answers won't be word for word the same as in the videos: language models aren't deterministic,
and small local models do make mistakes. The videos show the real runs, mistakes included.

## License

[MIT](LICENSE)
