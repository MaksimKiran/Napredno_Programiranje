import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {

        List<Integer> integerList = new ArrayList<>(100);
        List<String> stringList = new ArrayList<>(100);

        integerList.add(8);
        integerList.add(7);
        integerList.add(5);
        integerList.add(2);
        integerList.add(4);

        stringList.add("A");

        System.out.println(integerList);
        System.out.println(stringList);




    }
}
