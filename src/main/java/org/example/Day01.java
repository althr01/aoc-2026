package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day01 {
    public static void main(String[] args) {
        List<String> input = Input.readLines("/day01.txt");
        Map<Integer, Long> counts = countCommon(input);

        System.out.println(partOne(counts));
        System.out.println(partTwo(counts));
    }

    static long partOne(Map<Integer, Long> counts) {
        return productOfFirstThree(counts, Map.Entry.<Integer, Long>comparingByValue().reversed());

    }

    static long partTwo(Map<Integer, Long> counts) {
        return productOfFirstThree(counts, Map.Entry.comparingByValue());
    }

    private static long productOfFirstThree(Map<Integer, Long> counts,
                                            Comparator<Map.Entry<Integer, Long>> order) {
        return counts.entrySet().stream()
                .sorted(order)
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);
    }

    private static Map<Integer, Long> countCommon(List<String> input) {
        return input.stream()
                .collect(Collectors.groupingBy(Integer::parseInt, Collectors.counting()));
    }
}
