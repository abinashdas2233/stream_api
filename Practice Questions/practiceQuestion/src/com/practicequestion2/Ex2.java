package com.practicequestion2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Ex2 {

	public static void main(String[] args) {
		// First non-repeated character in a string
		String str = "java";
		Character ch=str.chars().mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
        .entrySet().stream()
        .filter(e -> e.getValue() == 1)
        .map(i->i.getKey())
        .findFirst()
        .orElse(null);
		System.out.println(ch);

	}

}
