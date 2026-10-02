package com.nit.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class FindTheFirstNumberGreaterThanTen {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(7, 8, 3, 17, 9, 3, 12, 6);
		Optional<Integer> finalResult = list.stream().filter(ele -> ele > 10).sorted(Comparator.naturalOrder())
				.findFirst();
		System.out.println(finalResult.get());
	}
}
