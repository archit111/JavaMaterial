package com.example.demo;


import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Geek{



    public static void main(String[] args) {

        List<Integer> res = Arrays.asList(81,45,54,76,98,23,43,98);

        Integer second = res.stream().sorted(Collections.reverseOrder()).skip(1).findFirst().orElse(-1);
        System.out.println(second);

        Integer maximum = res.stream().max(Integer::compareTo).orElseThrow();
        System.out.println(maximum);

        String input ="swiss";
        Optional<String> firstNonRepeat = Arrays.stream(input.split("")).filter(x->input.indexOf(x)==input.lastIndexOf(x)).findFirst();

        System.out.println(firstNonRepeat);

        List<String> names = Arrays.asList("java", "stream", "api");
        List<String> collect = names.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(collect);

        Integer summation = res.stream().reduce((a,b)-> a+b).orElse(-1);
        System.out.println(summation);

        Set<Integer> s = new HashSet<>();
        res.stream().filter(x->!s.add(x)).forEach(System.out::print);

        List<String> words = Arrays.asList("Java", "Stream", "API", "Code", "Fun");
        Map<Integer, List<String>> collect1 = words.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(collect1);

        String longestword=words.stream().sorted(Comparator.reverseOrder()).findFirst().orElse("");
        System.out.println(longestword);

        String word = "success";
        Map<String, Long> collect2 = Arrays.stream(word.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect2);
        collect2.entrySet().stream().filter(e -> e.getValue() > 2).forEach(e-> System.out.println(e.getKey()));

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean , List<Integer>> pp = numbers.stream().collect(Collectors.partitioningBy(x->x%2==0));

        List<Integer> even = pp.get(true);
        List<Integer> odd = pp.get(false);

        System.out.println(even);
        System.out.println(odd);



    }
}
