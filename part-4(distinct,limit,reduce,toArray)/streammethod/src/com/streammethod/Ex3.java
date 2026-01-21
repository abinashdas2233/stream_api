package com.streammethod;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Ex3 {

	public static void main(String[] args) {
		// reduce()
		List<String>stringList=Arrays.asList("A","B","C","D","1","2","3");
		Optional<String>reduceResult=stringList.stream().reduce((curr,acc)->{
			return curr+acc;
		});
		System.out.println(reduceResult.get());
	}

}
