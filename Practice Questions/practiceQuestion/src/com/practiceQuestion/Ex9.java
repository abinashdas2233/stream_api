package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex9 {

	public static void main(String[] args) {
		// Convert array to list
		int[] arr = {10, 20, 30};
		List<Integer>list=Arrays.stream(arr).boxed().collect(Collectors.toList());
		System.out.println(list);

	}

}
