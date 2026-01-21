package com.practicequestion2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex5 {
	public static void main(String[] args) {
		//Join strings with comma
		List<String> names = Arrays.asList("Java","Spring","Hibernate");
		String res=names.stream().collect(Collectors.joining(","));
		System.out.println(res);
	}

}
