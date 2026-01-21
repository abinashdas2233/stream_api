package com.practiceQuestion;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Ex13 {

	public static void main(String[] args) {
		// Find second highest number
		List<Integer>list=Arrays.asList(10, 40, 30, 20);
		int res=list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(res);
		

	}

}
