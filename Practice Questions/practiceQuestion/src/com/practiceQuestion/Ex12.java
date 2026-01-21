package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;

public class Ex12 {

	public static void main(String[] args) {
		// Find sum of all numbers
		List<Integer>list=Arrays.asList(2, 4, 6, 8);
		
		long sumResult=list.stream().mapToInt((i)->i).sum();
		System.out.println(sumResult);

	}

}
