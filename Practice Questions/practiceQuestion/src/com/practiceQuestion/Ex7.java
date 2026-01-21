package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;

public class Ex7 {

	public static void main(String[] args) {
		// Find the first element
		List<String>list=Arrays.asList("red", "blue", "green");
		
		list.stream().limit(1).forEach((i)->System.out.print(i));

	}

}
