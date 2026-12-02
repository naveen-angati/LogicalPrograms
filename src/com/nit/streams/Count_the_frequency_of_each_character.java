package com.nit.streams;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Count_the_frequency_of_each_character {
	
	public static void main(String[] args) {
		String name = "swiss";
		Map<Character,Long> result = name.chars().mapToObj(ch->(char)ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(result);
	}

}
