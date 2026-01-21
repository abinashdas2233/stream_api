package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex10 {

	public static void main(String[] args) {
		// Join strings
		List<String>list=Arrays.asList("A","B","C");
		
		String result=list.stream().collect(Collectors.joining(","));
		System.out.println(result);

	}

}
