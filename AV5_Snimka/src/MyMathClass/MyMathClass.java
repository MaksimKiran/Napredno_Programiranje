package MyMathClass;

import java.util.ArrayList;
import java.util.List;

public class MyMathClass{
    public MyMathClass() {}

    public static <T extends Number> double standardDeviation(List<T> numbers) {
        int N = numbers.size();
        double mu = numbers.stream().mapToDouble(Number::doubleValue).sum() / N;

        return Math.sqrt(numbers.stream().mapToDouble(Number::doubleValue).map(number -> Math.pow(number-mu, 2)).sum() / N);
    }

    public static void main(String[] args) {
        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Double> doubles = List.of(1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0, 9.0);
        List<Float> floats = List.of(1f, 2f, 3f, 4f, 5f, 6f, 7f, 8f, 9f);

        System.out.println(MyMathClass.standardDeviation(integers));
        System.out.println(MyMathClass.standardDeviation(doubles));
        System.out.println(MyMathClass.standardDeviation(floats));
    }
}
