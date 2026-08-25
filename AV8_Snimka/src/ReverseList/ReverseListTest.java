package ReverseList;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ReverseListTest<T> {

    public static <T> void reversePrint(Collection<T> collection){
        List<T> list = new ArrayList<>(collection);
        for (int i = list.size()-1; i>=0; i--) {
            System.out.print(list.get(i));
        }

    }

    public static void main(String[] args) {
        List<Integer> nums = List.of(1,2,3,4,5);
        reversePrint(nums);
    }
}


