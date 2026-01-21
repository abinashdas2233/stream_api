package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;

public class Ex8 {

	public static void main(String[] args) {
		// Remove duplicates
		List<Integer>list=Arrays.asList(1, 2, 2, 3, 4, 4);
		
		list.stream().distinct().forEach((i)->System.out.println(i));
		

	}

}
