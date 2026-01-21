package com.learn.map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex3 {

	public static void main(String[] args) {
		//write a programme to multiple 3 with each element in a list & store it  another list;
		List<Integer>list=Arrays.asList(4,5,6,7,8);
		List<Integer>multi=new ArrayList<>();
		multi=list.stream().map((i)->i*3).collect(Collectors.toList());
		
		System.out.println(multi);

	}

}
