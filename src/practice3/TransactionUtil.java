package practice3;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionUtil {

    public static Map<String, Double> calculateTotalAmountByUser(
            List<Transaction> transactions, LocalDate startDate, LocalDate endDate, double minimumAmount) {
        return transactions.stream()
                .filter(t -> !t.getDate().isBefore(startDate) &&
                        !t.getDate().isAfter(endDate))
                .collect(Collectors.groupingBy(Transaction::getUserId,
                        Collectors.summingDouble(Transaction::getAmount)))
                .entrySet().stream().filter(entry -> entry.getValue() >= minimumAmount)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
