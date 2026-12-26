# Episode 8: MCP server and client

▶ **Watch the video:** https://youtu.be/4bLO4iRfQAY <!-- video -->

The app connects to an MCP server and gives all of its tools to the model. The server is the
[orders MCP server](../orders-mcp-server) in this repo (made-up order data). Both use the
2026-07-28 MCP protocol (`protocol=MODERN`).

## Run it

Needs Java 25 and Ollama with `qwen3.5:9b` (see the [main README](../README.md)).

Terminal 1, the server (port 8090):

```bash
cd ../orders-mcp-server
./mvnw spring-boot:run
```

Terminal 2, this app (port 8080):

```bash
./mvnw spring-boot:run
```

## Try it

```bash
# ask the server which tools it has: one plain HTTP request
bash list_tools.sh

curl -G localhost:8080/support --data-urlencode "q=Where is my order A-1002?"
curl -G localhost:8080/support --data-urlencode "q=Has order a-1003 arrived yet?"
curl -G localhost:8080/support --data-urlencode "q=What's the status of order B-9999?"
```

The server logs a line for every tool call, so you can check that the model really used the tool.

## The code

- [SupportController.java](src/main/java/dev/c60/springai/SupportController.java): `defaultToolCallbacks(mcpTools)` hands every MCP tool to the model. The system prompt tells it to always use the tool: without that, the small model sometimes guessed the order status.
- [application.properties](src/main/resources/application.properties): the MCP client connection to `localhost:8090`
- Server side: [OrderTools.java](../orders-mcp-server/src/main/java/dev/c60/orders/OrderTools.java), one `@McpTool`
