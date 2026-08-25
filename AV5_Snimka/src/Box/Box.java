package Box;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Box<T> {
    private List<T> objects;

    public Box(List<T> objects) {
        this.objects = objects;
    }

    public Box() {
        objects = new ArrayList<>();
    }

    public void add(T object){
        this.objects.add(object);
    }

    public boolean isEmpty() {
        return objects.isEmpty();
    }

    public T drawItem() {
        if (isEmpty()){
            return null;
        }
        Random random = new Random();
        int index = random.nextInt(0, objects.size());
        T object = objects.get(index);
        objects.remove(index);
        return object;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (T object : objects) {
            sb.append(object.toString());
        }
        return sb.toString();
    }

    public static void main(String[] args){
        Box<Integer> integerBox = new Box<Integer>();
        integerBox.add(100);
        integerBox.add(200);
        integerBox.add(300);

        Box<String> stringBox = new Box<String>();
        stringBox.add("Maksim");
        stringBox.add("Aleks");
        stringBox.add("Kalin");

        System.out.println(integerBox.drawItem());
        System.out.println(stringBox.drawItem());
    }
}
