package FunctionalInterfaces;

import java.util.function.*;

public class FunctionalInterfacesTest {
    public static void main(String[] args) {

        Predicate<Integer> lessThan100 = new Predicate<Integer>() {
            @Override
            public boolean test(Integer integer) {
                return integer < 100;
            }
        };

        Predicate<Integer> lessThan1000 = i -> i < 1000;


        Supplier<Integer> IntegerSupplier = new Supplier<Integer>() {
            @Override
            public Integer get() {
                return 27;
            }
        };

        Supplier<Integer> IntegerSupplier2 = () -> 27;

        Consumer<String> StringConsumer = new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        };

//        Consumer<String> StringConsumer2 = System.out::println;
        Consumer<String> StringConsumer2 = s -> System.out.println(s);

        StringConsumer2.accept("yes");

        Function<Integer, String> IntegerToString = new Function<Integer, String>() {
            @Override
            public String apply(Integer integer) {
                return integer.toString();
            }
        };

        Function<Integer, String> IntegerToString2 = num -> String.format("Your number was %d", num);
        BiFunction<Integer, Integer, Double> IntegerDivision = new BiFunction<Integer, Integer, Double>() {
            @Override
            public Double apply(Integer integer, Integer integer2) {
                return (double) (integer / integer2);
            }
        };

        BiFunction<Integer, Integer, Double> IntegerDivision2 = (a, b) -> (double) a/b;





    }
}
