package com.lambdaLearn;

import java.util.*;
import java.util.stream.Collectors;

public class Ex2 {

	public static void main(String[] args) {
		// anyMatch()
		List<String> list = Arrays.asList("apple", "andhra", "abhi", "boy");
		// here if any word in a list start with "a" it will return true
		boolean res = list.stream().anyMatch((value) -> {
			return value.startsWith("a");
		});
		System.out.println(res);// true

		// allMatch()
		List<String> list2 = Arrays.asList("apple", "andhra", "abhi");
		// here all words starts with "a" it will return true
		boolean res2 = list2.stream().allMatch((value) -> {
			return value.startsWith("a");
		});
		System.out.println(res2);// true

		// noneMatch()

		List<String> list3 = Arrays.asList("apple", "andhra", "abhi");
		// if all the element not match then it will return true
		boolean res3 = list3.stream().noneMatch((value) -> {
			return value.startsWith("a");
		});
		System.out.println(res3);

	}

}
