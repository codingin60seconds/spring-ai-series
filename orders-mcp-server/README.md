# Orders MCP server

An MCP server with one tool, `getOrderStatus`, built with Spring AI's `@McpTool`. Episodes
[8](../ep08-mcp), [9](../ep09-observability), [10](../ep10-cloud-model) and [11](../ep11-agents) connect to it.

The orders are **made-up demo data** (A-1001, A-1002, A-1003). In a real server, the tool would call your
order database or API.

## Run it

Needs Java 25. No AI model: the server only runs the tool.

```bash
./mvnw spring-boot:run      # listens on localhost:8090
```

## Try it

Ask it for its tools (from the [ep08-mcp](../ep08-mcp) folder):

```bash
bash list_tools.sh
```

## The code

- [OrderTools.java](src/main/java/dev/c60/orders/OrderTools.java): the `@McpTool`, read-only and idempotent, logs every call
- [application.properties](src/main/resources/application.properties): port 8090, server name `orders`, the 2026-07-28 protocol (`protocol=MODERN`)
