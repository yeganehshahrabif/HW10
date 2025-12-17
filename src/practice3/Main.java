package practice3;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        List<Transaction> transactions = Arrays.asList(
                new Transaction("transactin1", "user1", 1000, LocalDate.of(2024, 1, 10)),
                new Transaction("transactin2", "user2", 1500, LocalDate.of(2024, 1, 15)),
                new Transaction("transactin3", "user3", 500, LocalDate.of(2024, 1, 12)),
                new Transaction("transactin4", "user4", 3000, LocalDate.of(2024, 4, 15))
        );
        Map<String, Double> result = TransactionUtil.calculateTotalAmountByUser(
                transactions, LocalDate.of(2024, 1, 1)
                , LocalDate.of(2024, 1, 22), 1000);
        System.out.println(result);


    }
}
