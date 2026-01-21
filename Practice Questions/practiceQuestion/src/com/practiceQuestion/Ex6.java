package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex6 {

	public static void main(String[] args) {
		//sorting a list using stream
		List<Integer> list = Arrays.asList(5, 1, 4, 2, 3);

        List<Integer> sortedList = list.stream()
                                       .sorted()
                                       .collect(Collectors.toList());

        System.out.println(sortedList);

	}

}
