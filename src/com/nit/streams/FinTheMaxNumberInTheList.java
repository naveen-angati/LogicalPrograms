package com.nit.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class FinTheMaxNumberInTheList {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

		Optional<Integer> maxNum = list.stream().reduce(Integer::max);
		System.out.println(maxNum.get());

		Optional<Integer> maxNumber = list.stream().reduce((a, b) -> Integer.min(a, b));
		System.out.println(maxNumber.get());

		Optional<Integer> min = list.stream().sorted().findFirst();
		System.out.println(min.get());

		Optional<Integer> max = list.stream().sorted(Comparator.reverseOrder()).findFirst();
		System.out.println(max.get());
	}

}
