# Episode 4: Tool calling

▶ **Watch the video:** https://youtu.be/yyMh2gSCrkw <!-- video -->

Give the model Java methods it can call: `@Tool` methods that read the clock and set an alarm. The alarm
tool uses **tool call confirmation** (new in Spring AI 2.1): it doesn't run until a person approves it.

## Run it

Needs Java 25 and Ollama with `qwen3.5:9b` (see the [main README](../README.md)).

```bash
./mvnw spring-boot:run
```

## Try it

```bash
curl -G localhost:8080/assistant --data-urlencode "message=What time is it right now?"

# the alarm waits for approval instead of running
curl -G localhost:8080/assistant --data-urlencode "message=Set an alarm for 10 minutes from now."
```

## The code

- [DateTimeTools.java](src/main/java/dev/c60/springai/DateTimeTools.java): two `@Tool` methods; `createAlarm` has `requiresConfirmation = true`
- [AssistantController.java](src/main/java/dev/c60/springai/AssistantController.java): passes the tools, then checks `ToolCallDecisions.awaitingDecision(...)` for calls waiting on a person
- [application.properties](src/main/resources/application.properties): `temperature=0.1` made the small model pick the right tool more reliably

This demo stops at "waiting for approval". To allow or deny a paused call and continue, see the
tool calling page of the [Spring AI reference docs](https://docs.spring.io/spring-ai/reference/).
