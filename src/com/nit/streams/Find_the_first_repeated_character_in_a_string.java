package com.nit.streams;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_the_first_repeated_character_in_a_string {

	public static void main(String[] args) {
		String str = "programming";
		Map<Character, Long> result = str.chars().mapToObj(ch -> (char) ch)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
		Character character = result.entrySet().stream().filter(ch -> ch.getValue() > 1).map(map -> map.getKey()).findFirst().get();
		System.out.println(character);

		Set<Character> secChar = new HashSet<>();
		Character resultTwo = str.chars().mapToObj(ch -> (char) ch).filter(ch -> !secChar.add(ch)).findFirst().orElse(null);
		System.out.println(resultTwo);
	}

}
