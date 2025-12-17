package lambda_practice1;

import java.util.function.Consumer;
import java.util.stream.IntStream;

public class LambdaUtil {

//    print text using method reference
    public static void print(String text) {
        Consumer<String> printer = System.out::println;
        printer.accept(text);
    }

//    sum 2 numbers using lambda
    public static void sum(int a, int b) {
       Calculator c = (x, y) -> x+y;
        System.out.println(c.calculate(a,b));
    }

//    execute runnable using lambda
    public static void execute(Runnable r) {
        r.run();
    }

//    print numbers using method reference and stream
    public static void showNumbers(int n) {
        IntStream.rangeClosed(1, n).forEach(System.out::println);
    }
}
