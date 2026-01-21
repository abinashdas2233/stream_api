package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Ex5 {

	public static void main(String[] args) {
		// count number greater then 10
		List<Integer>list=Arrays.asList(5, 11, 20, 9, 18);
		
		//Approach-1 using lamabda
		Predicate<Integer>p=(i)->i>10;
		
		for(int i:list) {
			if(p.test(i)) {
				System.out.println(i);
			}
		}
		
		//approach using stream
		list.stream().filter((i)->i>10).forEach((i)->System.out.print(i+" -> "));
		
		
		
	}

}
