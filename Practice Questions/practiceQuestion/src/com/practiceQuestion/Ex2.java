package com.practiceQuestion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Ex2 {

	public static void main(String[] args) {
		// Convert list of strings to uppercase
		List<String>list=Arrays.asList("apple","cat","abinash");
		
		//Approach-1 using lambda
		Function<String, String>f=(i)->{
			return i.toUpperCase();
		};
		
		List<String>upperCaseList=new ArrayList<String>();
		for(String words:list) {
			upperCaseList.add(f.apply(words));
		}
		System.out.println(upperCaseList);
		
		
		//Approach-2 using Stream
		list.stream().map((i)->i.toUpperCase()).forEach(i->System.out.println(i));

	}

}
