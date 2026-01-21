package com.practicequestion2;

import java.util.Arrays;
import java.util.List;

public class Ex4 {

	public static void main(String[] args) {
		//Second highest number
		List<Integer> list = Arrays.asList(10,20,30,40,60,70);
		int res=list.stream().sorted((val1,val2)->val2-val1).skip(1).findFirst().get();
		System.out.println(res);


	}

}
