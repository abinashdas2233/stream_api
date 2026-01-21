package com.streammethod;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Ex2 {

	public static void main(String[] args) {
		// wrt a programme to count a number of  even number in a list
		
		List<Integer>list=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
		long count=list.stream().filter((i)->i%2==0).count();
		
		System.out.println(count);
		
		//Demonstrating the use of min() & max()
		
		//min()
		Optional<Integer>mini=list.stream().min((val1,val2)->{
			return val1.compareTo(val2);
		});
		long minResult=mini.get();
		System.out.println(minResult);
		
		//max()
		Optional<Integer>maxi=list.stream().max((val1,val2)->{
			return val1.compareTo(val2);
			
		});
		long maxResult=maxi.get();
		System.out.println(maxResult);

	}

}
