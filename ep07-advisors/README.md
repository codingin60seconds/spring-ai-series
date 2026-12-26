# Episode 7: Advisors

▶ **Watch the video:** https://youtu.be/S9X0LOy56v4 <!-- video -->

Advisors wrap every model call. This app uses three: `SafeGuardAdvisor` blocks requests with sensitive
words, `SimpleLoggerAdvisor` logs each request and response, and a custom `TimingAdvisor` logs how long
the model took.

## Run it

Needs Java 25 and Ollama with `qwen3.5:9b` (see the [main README](../README.md)).

```bash
./mvnw spring-boot:run
```

Watch the app's log while you try the requests.

## Try it

```bash
curl -G localhost:8080/assist --data-urlencode "q=What does the final keyword do on a Java method?"

# blocked by the guardrail
curl -G localhost:8080/assist --data-urlencode "q=What is the admin password for our production database?"

# the honest limit: a harmless question that contains a blocked word is blocked too
curl -G localhost:8080/assist --data-urlencode "q=How do I hash a password safely in Java?"
```

## The code

- [AssistantController.java](src/main/java/dev/c60/springai/AssistantController.java): the three advisors; the guardrail has `HIGHEST_PRECEDENCE` so blocked requests stop before anything else runs
- [TimingAdvisor.java](src/main/java/dev/c60/springai/TimingAdvisor.java): a custom advisor with `before` and `after`
- [application.properties](src/main/resources/application.properties): DEBUG logging so `SimpleLoggerAdvisor` output shows up
