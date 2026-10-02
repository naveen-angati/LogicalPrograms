package com.nit.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SumOfSquaresOfEvenNumbersInList {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
		Optional<Integer> sum = list.stream().filter(ele->ele % 2 == 0).map(ele->ele * ele).reduce(Integer::sum);
		System.out.println(sum.get());
	}
}
