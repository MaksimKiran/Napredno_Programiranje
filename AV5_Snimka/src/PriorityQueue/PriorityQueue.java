package PriorityQueue;

import java.util.ArrayList;
import java.util.List;

public class PriorityQueue<T> {

    static class Nigger{
        private String ballSmell;
        private String smegmaTaste;

        public Nigger(String ballSmell, String smegmaTaste) {
            this.ballSmell = ballSmell;
            this.smegmaTaste = smegmaTaste;
        }

        @Override
        public String toString() {
            return String.format("This NIGGER's balls smell like %s and his SMEGMA tastes like %s", ballSmell, smegmaTaste);
        }
    }
    private List<T> objects;
    private List<Integer> priorities;

    public PriorityQueue(List<T> objects, List<Integer> priorities) {
        this.objects = objects;
        this.priorities = priorities;
    }

    public PriorityQueue(){
        objects = new ArrayList<>();
        priorities = new ArrayList<>();
    }

    // Always sorted highest to lowest priority
    public void add(T object, Integer priority) {
        int i;
        for (i=0; i<objects.size(); i++) {
            if (priorities.get(i) < priority) break;
        }
        objects.add(i, object);
        priorities.add(i, priority);
    }

    public T remove(){
        if (objects.isEmpty()){
            return null;
        }
        T prio = objects.get(0);
        objects.remove(0);
        priorities.remove(0);
        return prio;
    }

    public static void main(String[] args) {
        PriorityQueue<Nigger> jiggaboos = new PriorityQueue<Nigger>();
        Nigger aleks = new Nigger("fruity", "lasaga");
        Nigger kalin = new Nigger("death", "epstein-juice");
        Nigger kanev = new Nigger("starvation", "pbJelly");

        jiggaboos.add(aleks, 5);
        jiggaboos.add(kalin, 1);
        jiggaboos.add(kanev, 3);

        System.out.println(jiggaboos.remove());
        System.out.println(jiggaboos.remove());
        System.out.println(jiggaboos.remove());

    }
}
