package com.nit.streams;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_duplicate_characters_in_a_string {

	public static void main(String[] args) {
		String name = "swissi";
		Map<Character, Long> result = name.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().filter(map->map.getValue()>1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		System.out.println(result);
	}

}
