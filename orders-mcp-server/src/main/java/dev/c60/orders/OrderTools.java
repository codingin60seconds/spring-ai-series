package dev.c60.orders;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
class OrderTools {

    private static final Logger log = LoggerFactory.getLogger(OrderTools.class);

    record Order(String id, String status, String item, String eta) {}

    // Made-up demo data: in a real server this would be your order database or API.
    private static final Map<String, Order> ORDERS = Map.of(
            "A-1001", new Order("A-1001", "SHIPPED", "Mechanical keyboard", "2026-12-28"),
            "A-1002", new Order("A-1002", "PROCESSING", "27-inch monitor", "2027-01-04"),
            "A-1003", new Order("A-1003", "DELIVERED", "USB-C dock", "2026-12-20"));

    @McpTool(name = "getOrderStatus", description = "Get the status, item and delivery date of an order by its id",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false,
                    idempotentHint = true))
    public Order getOrderStatus(
            @McpToolParam(description = "The order id, for example A-1001", required = true) String orderId) {
        log.info("getOrderStatus called with orderId={}", orderId);
        Order order = ORDERS.get(orderId.trim().toUpperCase());
        if (order == null) {
            throw new IllegalArgumentException("No order with id " + orderId);
        }
        return order;
    }
}
