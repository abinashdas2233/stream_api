package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;

public class Ex16 {

	public static void main(String[] args) {
		//  Average salary
		List<Integer>list=Arrays.asList(4000,6000,8000);
		
		double res=list.stream().mapToInt(i->i).average().getAsDouble();
		System.out.println(res);

	}

}
