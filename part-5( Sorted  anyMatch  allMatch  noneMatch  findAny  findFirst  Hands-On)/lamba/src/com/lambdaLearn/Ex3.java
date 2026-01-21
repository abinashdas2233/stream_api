package com.lambdaLearn;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Ex3 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("abhi", "kanha", "july", "happy");
		// findFirst()
		Optional<String> option = list.stream().findFirst();
		System.out.println(option.get());

		// findAny()
		Optional<String> option2 = list.stream().findAny();
		System.out.println(option2.get());

	}
}
