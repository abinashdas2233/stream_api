package com.practiceQuestion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Ex3 {
	public static void main(String[] args) {
	//  Get length of each string
				List<String>list=Arrays.asList("java", "python", "go");
				
				//Approach-1 using lambda
				Function<String,Integer>f=(i)->{
					return i.length();
				};
				List<Integer>wordLength=new ArrayList<>();
				for(String word:list) {
					wordLength.add(f.apply(word));
				}
				System.out.println(wordLength);
				
				//Approach-2 using stream
				list.stream().map((i)->i.length()).forEach((i)->System.out.println(i));

	}

}
