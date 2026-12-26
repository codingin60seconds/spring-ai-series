package dev.c60.springai;

import java.util.concurrent.atomic.AtomicInteger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

class TicketTools {

    private static final Logger log = LoggerFactory.getLogger(TicketTools.class);
    private final AtomicInteger next = new AtomicInteger(1);

    @Tool(description = "Open a support ticket about an order that is not delivered yet. Returns the ticket id.")
    String openTicket(@ToolParam(description = "The order id") String orderId,
                      @ToolParam(description = "One short sentence: why the ticket is opened") String reason) {
        String id = "T-" + next.getAndIncrement();
        log.info("openTicket {} for {}: {}", id, orderId, reason);
        return id;
    }
}
