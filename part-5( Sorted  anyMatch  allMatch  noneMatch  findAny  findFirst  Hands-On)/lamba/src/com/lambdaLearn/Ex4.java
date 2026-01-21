package com.lambdaLearn;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Ex4 {

	public static void main(String[] args) {
		// concatination streams

		List<String> animals = Arrays.asList("tiger", "elephant", "lion", "horse");
		List<String> birds = Arrays.asList("parrot", "peacock", "hen", "eagle");

		Stream<String> s1 = animals.stream();
		Stream<String> s2 = birds.stream();

		List<String> con = Stream.concat(s1, s2).collect(Collectors.toList());
		System.out.println(con);

	}

}
