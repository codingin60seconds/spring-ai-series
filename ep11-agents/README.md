# Episode 11 (finale): Build an AI agent

▶ **Watch the video:** https://youtu.be/rP6dKvh4lYA <!-- video -->

An agent is a model plus a loop plus tools. This `ChatClient` gets remote tools (the orders MCP server)
and a local tool (open a support ticket), and works through a task on its own: check every order, then
open a ticket for each one that isn't delivered yet.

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
curl -G localhost:8080/agent --data-urlencode "task=Check orders A-1001, A-1002 and A-1003. Open a support ticket for every order that is not delivered yet."

# how many model calls and tool calls the task took
curl -s localhost:8080/actuator/prometheus | grep -E "^(gen_ai_client_operation_seconds_count|spring_ai_tool_seconds_count)"
```

Check the logs: the server logs every `getOrderStatus` call, and this app logs every `openTicket`.
In the demo data, A-1001 and A-1002 aren't delivered, and A-1003 is.

## The code

- [AgentController.java](src/main/java/dev/c60/springai/AgentController.java): `defaultToolCallbacks(mcpTools)` (remote) + `defaultTools(new TicketTools())` (local)
- [TicketTools.java](src/main/java/dev/c60/springai/TicketTools.java): a local `@Tool` that returns a ticket id
