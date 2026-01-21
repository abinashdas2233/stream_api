package com.practiceInterview;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Ex2 {
    // Find the first non-repeated character in a string.

    public static void main(String[] args) {

        String str = "java is  best";

        Character ch =
                str.chars()
                   .mapToObj(i -> (char) i)
                   .collect(Collectors.groupingBy(
                           Function.identity(),
                           Collectors.counting()))
                   .entrySet()
                   .stream()
                   .filter(e -> e.getValue() == 1)
                   .map(Map.Entry::getKey)
                   .findFirst()
                   .orElse(null);

        System.out.println(ch);
    }
}
