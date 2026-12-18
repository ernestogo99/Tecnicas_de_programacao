package org.example.utils.myStream;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MyStream {
    public static void main(String[] args) {
        var value1= Stream.generate(()-> Math.random())
                .limit(10)
                .toList();
        for (var value:value1){
            System.out.println(value);
        }
        System.out.println("---------------------------------------------------");
        var value2= Stream.of("Maria","João","José")
                .filter(name->name.length()>4)
                .map(String::toUpperCase)
                .toList();
        value2.forEach(System.out::println);
        System.out.println("---------------------------------------------------");
        var value3= Stream.of("Maria","João","José")
                .filter(name->name.endsWith("a"))
                .anyMatch(name->name.toUpperCase().contains("M"));
        System.out.println(value3);
        System.out.println("---------------------------------------------------");
        var value4= Stream.of("Maria","João","José")
                .reduce("", (s1, s2) -> s1 + ", " + s2).replaceFirst(", ", "");
        System.out.println(value4);
        System.out.println("---------------------------------------------------");
        var value5= IntStream.of(1,2,3,4,5,7,8).average();
        System.out.println(value5);
        List<Integer> values= List.of(3,6,9,12);
        List <Integer> values2= List.of(1,2,3,4,5,6,7,8,9,10,11,12);

        var newValues=values2.stream()
                .filter(values::contains)
                .peek(n ->System.out.printf("Filtered value: %d%n", n))
                .map(n->values.stream().reduce(n,(n1,n2)->n1-n2))
                .peek(n ->System.out.printf("Mapped value: %d%n", n))
                .toList();
        System.out.println(newValues);
    }
}
