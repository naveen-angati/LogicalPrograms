package com.nit.streams;

import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class The_first_non_repeated_character_in_a_string {
	
	public static void main(String[] args) {
		String name = "Naveen";
		Entry<Character,Long> map = name.chars().mapToObj(ch->(char)ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(ele->ele.getValue() == 1).findFirst().get();
		System.out.println(map);
	}

}
