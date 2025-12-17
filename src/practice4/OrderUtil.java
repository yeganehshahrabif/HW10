package practice4;

import practice3.Transaction;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderUtil {

    public static Map<String, Double> calculateTotalSpentByCustomer(List<Order> orders, LocalDate startDate
            , LocalDate endDate, double priceThreshold, double totalAmountThreshold) {
        return orders.stream().filter(o -> !o.getDate().isBefore(startDate) &&
                        !o.getDate().isAfter(endDate))
                .filter(o -> o.getItems().stream().anyMatch(i -> i.getPrice() > priceThreshold))
                .collect(Collectors.groupingBy(Order::getCustomerId,
                        Collectors.summingDouble(o -> o.getItems().stream().mapToDouble(Item::getPrice).sum())))
                .entrySet().stream().filter(e -> e.getValue() >= totalAmountThreshold)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

    }
}
