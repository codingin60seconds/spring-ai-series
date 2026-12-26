# Episode 10: From local to cloud

▶ **Watch the video:** https://youtu.be/C_7dVCn2Cgs <!-- video -->

The same support app, now running on a cloud model: Groq's `openai/gpt-oss-20b`, through Spring AI's
OpenAI starter (Groq offers an OpenAI-compatible API). No Java code changes, only configuration.

## Run it

Needs Java 25, a free [Groq](https://console.groq.com) API key, and the [orders MCP server](../orders-mcp-server)
running. Ollama is still the embedding model here (`spring.ai.model.embedding=ollama`), but this demo doesn't call it.

Put the key in an environment variable. Never write it into `application.properties` or commit it.

```bash
export GROQ_API_KEY=your-key-here     # PowerShell: $env:GROQ_API_KEY="your-key-here"
```

Terminal 1:

```bash
cd ../orders-mcp-server
./mvnw spring-boot:run
```

Terminal 2 (with `GROQ_API_KEY` set):

```bash
./mvnw spring-boot:run
```

## Try it

```bash
bash list_models.sh     # the model ids Groq offers (needs python)

curl -G localhost:8080/support --data-urlencode "q=Where is my order A-1002?"
curl -G localhost:8080/support --data-urlencode "q=Has order A-1003 arrived yet?"
curl -G localhost:8080/support --data-urlencode "q=What's the status of order B-9999?"

curl -s localhost:8080/actuator/prometheus | grep -E "^(gen_ai|spring_ai)"
```

## The code

- [application.properties](src/main/resources/application.properties): `spring.ai.model.chat=openai` picks the OpenAI starter for chat; `base-url` points it at Groq; the key comes from `${GROQ_API_KEY}`
- `replay-reasoning-content=false`: without it, Groq rejected the second request of a tool call with a 400 error about `reasoning_content`
- [SupportController.java](src/main/java/dev/c60/springai/SupportController.java): unchanged from episode 9
