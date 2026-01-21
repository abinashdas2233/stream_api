package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Ex1 {

	public static void main(String[] args) {
		// Print all even numbers from a list
		List<Integer>numbers=Arrays.asList(1,2,3,4,5,6);
		//approach-1 using lambda
		Predicate<Integer>p=(i)->i%2==0;
		for(int i:numbers) {
			if(p.test(i)) {
				System.out.print(i);
			}
		}
		
		
		//apporach-2 (using stream)
		
		numbers.stream().filter((i)->i%2==0).forEach((j)->System.out.print(j));

	}

}
