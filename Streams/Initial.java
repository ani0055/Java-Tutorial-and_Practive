// package Streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Initial {
    public static void main(String[] args) {
        List<List<String>> list = new ArrayList<>();
        List<Integer> arr = Arrays.asList(23,24,36,45,12,11,52,7,33,9,3);

        list.add(List.of("Something","Everything","Nothing"));
        list.add(List.of("Everywhere", "Nowhere", "Somewhere"));
        list.add(List.of("Somebody","Everybody","Nobody"));

        list.stream()
            .flatMap(List :: stream)
            .filter(n -> n.startsWith("S"))
            .sorted()
            .forEach(System.out::println);

        arr.stream()
            .filter(n -> n%2 != 0 && n>10)
            .map(n -> n*n)
            .forEach(System.out :: println);


    }

}
