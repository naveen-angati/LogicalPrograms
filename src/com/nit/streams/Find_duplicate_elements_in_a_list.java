package com.nit.streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_duplicate_elements_in_a_list {
	
	public static void main(String[] args) {
		
		List<Integer> list = List.of(19,33,55,7,3,7,33);
		List<Integer> result = list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(ch->ch.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toList());
		System.out.println(result);
		
		List<Integer> numList = Arrays.asList(19,33,55,7,3,7,33);
		Set<Integer> seen = new HashSet<>();
		Set<Integer> finalResult = numList.stream().filter(ele->!seen.add(ele)).collect(Collectors.toSet());
		System.out.println(finalResult);
		
		Set<Integer> setList = new HashSet<>();
		System.out.println(setList.add(10));
		System.out.println(setList.add(10));

	}

}
