package com.practiceQuestion;


import java.util.Arrays;
import java.util.List;

import java.util.function.Predicate;

public class Ex4 {

	public static void main(String[] args) {
	//Filter names starting with A
		List<String>list=Arrays.asList("Amit", "Sam", "Anil", "Bob");
		
		//approach-1 using lambda
		Predicate<String>p=(i)->{char[]ch=i.toCharArray();
				   return ch[0]=='A';};
				
		for(String word:list) {
			if(p.test(word)) {
				System.out.println(word);
			}
		}
		//approach-2 using stream
		list.stream().filter((i)->{char[]ch=i.toCharArray();
				   return ch[0]=='A';}).forEach(i->System.out.println(i));
		

}
}
