package com.filter;

import java.util.Arrays;
import java.util.List;

public class Ex2 {

    public static void main(String[] args) {

        // find even number from stream
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        list.stream()
            .filter(i -> i % 2 == 0)
            .forEach(i -> System.out.print(i + " "));
    }

}
