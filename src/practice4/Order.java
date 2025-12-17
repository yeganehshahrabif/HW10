package practice4;

import java.time.LocalDate;
import java.util.List;

public class Order {
    private String orderId;
    private String customerId;
    List<Item> items;
    LocalDate date;

    public Order(String orderId, String customerId, List<Item> items, LocalDate date) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.date = date;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<Item> getItems() {
        return items;
    }

    public LocalDate getDate() {
        return date;
    }
}
