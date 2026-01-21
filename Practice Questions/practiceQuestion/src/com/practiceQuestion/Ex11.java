package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Ex11 {

	public static void main(String[] args) {
		// Find max & min
		List<Integer>list=Arrays.asList(10, 5, 18, 25, 3);
		
		//minimum
		
		Optional<Integer> mini=list.stream().min((val1,val2)->{
			return val1.compareTo(val2);
		});
		
		long minResult=mini.get();
		System.out.println("minimum-"+minResult);
		
		
		//maximum
		Optional<Integer>maxi=list.stream().max((val1,val2)->{
			return val1.compareTo(val2);
		});
		
		long maxResult=maxi.get();
		System.out.println("maximum-"+maxResult);
		
		

	}

}
