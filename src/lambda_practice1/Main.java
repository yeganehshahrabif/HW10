package lambda_practice1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

       LambdaUtil.print("Hello World");
       LambdaUtil.sum(10,25);
       LambdaUtil.execute(() -> System.out.println("Run with lambda"));
       LambdaUtil.showNumbers(10);
    }
}