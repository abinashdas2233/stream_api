package com.practicequestion2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex11 {

	public static void main(String[] args) {
		// Longest word
		String str="java is java and java is powerful";
		
		String[]s=str.split(" ");
		List<String>res=Arrays.stream(s).sorted((val1,val2)->val2.length()-val1.length()).limit(1).collect(Collectors.toList());
		System.out.println(res);
	}

}
