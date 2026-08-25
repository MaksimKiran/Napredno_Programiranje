package Container;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Container<T extends Weightable> implements Weightable{
    private List<T> elements;

    public Container(List<T> elements) {
        this.elements = elements;
    }

    public Container() {
        elements = new ArrayList<>();
    }

    public void addElement(T element) {
        elements.add(element);
    }

    public List<T> lighterThan(T elem) {
        return elements.stream().filter(e -> e.measureWeight() < elem.measureWeight()).toList();
    }

    public List<T> between(T a, T b) {
        return elements.stream().filter(e -> e.measureWeight() < b.measureWeight()).filter(e -> e.measureWeight() > a.measureWeight()).toList();

    }

    public static <A extends Weightable, B extends Weightable> int compare(Container<A> a, Container<B> b) {
        if (a.measureWeight() == b.measureWeight()){
            return 0;
        }
        return a.measureWeight() > b.measureWeight() ? -1 : 1;
    }

    @Override
    public double measureWeight() {
        double totalWeight = 0;
        for (T elem : elements) {
            totalWeight += elem.measureWeight();
        }
        return totalWeight;
    }

    public static void main(String[] args) {

    }


}
