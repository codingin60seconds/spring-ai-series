# Episode 2: AI answers as Java records

▶ **Watch the video:** https://youtu.be/powFSXMfVYY <!-- video -->

Instead of free text, the model's answer becomes a Java record with `.entity(...)`: a code review as a
`CodeReview` record, and order lines pulled out of an email as a `List<OrderLine>`, with schema validation.

## Run it

Needs Java 25 and Ollama with `qwen3.5:9b` (see the [main README](../README.md)).

```bash
./mvnw spring-boot:run
```

## Try it

From this folder (the sample files are in [samples/](samples)):

```bash
curl -X POST localhost:8080/review -H "Content-Type: text/plain" --data-binary @samples/Greeter.java
curl -X POST localhost:8080/orders -H "Content-Type: text/plain" --data-binary @samples/email.txt
```

Keep the `Content-Type: text/plain` header. Without it, curl sends the file as form data, Spring turns it into
URL-encoded text (`public+class+Greeter+%7B`...), and that is what the model gets to read. (The video's
commands leave the header out; the model still coped there, but the answers are better with it.)

## The code

- [ReviewController.java](src/main/java/dev/c60/springai/ReviewController.java): `/review` returns a `CodeReview`, `/orders` returns a validated `List<OrderLine>`
- [CodeReview.java](src/main/java/dev/c60/springai/CodeReview.java), [OrderLine.java](src/main/java/dev/c60/springai/OrderLine.java): the records the answers turn into
- [application.properties](src/main/resources/application.properties): DEBUG logging for the advisors, so you can see the format instructions Spring AI adds to the prompt

## Remember

A record guarantees the **shape** of the answer, not that it's **true**. Check the values.
