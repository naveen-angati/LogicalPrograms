package com.nit.streams;

import java.util.Arrays;
import java.util.List;

public class CountGreaterThanTenInTheList {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(17, 8, 13, 7, 9, 31, 2, 61);
		long count = list.stream().filter(ele -> ele > 10).count();
		System.out.println(count);
	}
}
