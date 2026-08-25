package Benfords_Law;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Counter {
    int countingArray[];

    public Counter() {
        this.countingArray = new int[10];
    }

    public void addToCounter(int digit){
        countingArray[digit]++;
    }

    @Override
    public String toString() {
        int sum = Arrays.stream(countingArray).sum();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i=1; i<countingArray.length; i++){
            stringBuilder.append(String.format("%d: %.3f\n", i, (float) countingArray[i]/sum));
        }
        return stringBuilder.toString();
    }
}

class BenfordLawExperiment{
    List<Integer> numbers;
    private Counter counter;

    public BenfordLawExperiment(List<Integer> numbers) {
        this.numbers = numbers;
        this.counter = new Counter();
    }

    public void readData(InputStream inputStream){
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        bufferedReader.lines().forEach(l -> numbers.add(Integer.parseInt(l)));
    }

    public void conductExperiment(){
        numbers.stream().map(this::getFirstDigit).forEach(d -> counter.addToCounter(d));
    }

    private int getFirstDigit(Integer number){
        while(number>=10){
            number/=10;
        }
        return number;
    }

    @Override
    public String toString() {
        return counter.toString();
    }
}

public class BenfordLawTest {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        BenfordLawExperiment experiment = new BenfordLawExperiment(list);
        try{
            experiment.readData(new FileInputStream("C:\\Users\\Maksi\\IdeaProjects\\Napredno_Ispit_Priprema\\Numbers.txt"));
            experiment.conductExperiment();
            System.out.println(experiment);
        } catch (FileNotFoundException e){
            e.printStackTrace();
        }


    }
}
