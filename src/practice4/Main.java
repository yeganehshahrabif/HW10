package practice4;

import practice3.TransactionUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
                new Order("order1", "customer1", Arrays.asList(new Item("mantu", 990), new Item("scarf", 500)),
                        LocalDate.of(2026, 1, 10)),
                new Order("order2", "customer2", Arrays.asList(new Item("pants", 800), new Item("hat", 450)),
                        LocalDate.of(2026, 1, 16)),
                new Order("order3", "customer3", Arrays.asList(new Item("socks", 80)),
                        LocalDate.of(2026, 1, 18)),
                new Order("order4", "customer4", Arrays.asList(new Item("pants", 700), new Item("T shirt", 900)),
                        LocalDate.of(2026, 1, 25)));
        Map<String, Double> result = OrderUtil.calculateTotalSpentByCustomer(orders
                , LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 24)
                , 500, 600);
        System.out.println(result);
    }
}
