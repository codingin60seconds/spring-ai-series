# Episode 9: Observability

▶ **Watch the video:** https://youtu.be/2tZ_qBfrUs4 <!-- video -->

Spring AI records metrics for every model call and tool call, including token counts. With Spring Boot
Actuator and the Prometheus registry you can see them at `/actuator/prometheus`. Same support app as
[episode 8](../ep08-mcp).

## Run it

Needs Java 25, Ollama with `qwen3.5:9b`, and the [orders MCP server](../orders-mcp-server) running.

Terminal 1:

```bash
cd ../orders-mcp-server
./mvnw spring-boot:run
```

Terminal 2:

```bash
./mvnw spring-boot:run
```

## Try it

```bash
curl -G localhost:8080/support --data-urlencode "q=Where is my order A-1002?"
curl -G localhost:8080/support --data-urlencode "q=Has order A-1003 arrived yet?"
curl -G localhost:8080/support --data-urlencode "q=What's the status of order B-9999?"

# the metrics
curl -s localhost:8080/actuator/prometheus | grep -E "^(gen_ai|spring_ai)"
```

Look at `gen_ai_client_operation_seconds` (model calls), `spring_ai_tool_seconds` (tool calls) and
`gen_ai_client_token_usage_total` (tokens). Each question with a tool call costs two model calls.

## The code

- [pom.xml](pom.xml): `spring-boot-starter-actuator` and `micrometer-registry-prometheus`
- [application.properties](src/main/resources/application.properties): exposes the `prometheus` endpoint
- No code changes: the metrics come with Spring AI
