package practice2;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> words = new ArrayList<>();

        while (true) {
            System.out.print("Enter a word: ");
            String word = sc.nextLine();
            if (word.equalsIgnoreCase("exit")) {
                break;
            }
            words.add(word);
            Map<Integer, List<String>> map = words.stream()
                    .collect(Collectors.groupingBy(String::length));

            String result = map.entrySet().stream()
                    .map(e -> e.getKey()
                            + ":[“" + String.join("”,“", e.getValue())
                            + "”]").collect(Collectors.joining(", " ,"[" ,"]"));
            System.out.println("Current status: " + result);
        }
    }
}
