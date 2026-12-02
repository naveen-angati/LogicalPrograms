package com.nit.streams;

import java.util.Comparator;
import java.util.List;

public class Find_the_top_three_highest_paid_employees {

	public static void main(String[] args) {
		List<Employee> empList = List.of(new Employee("Naveen", 50000d, "HR"), new Employee("ABC", 50000d, "HR"),
				new Employee("Shankar", 60000d, "IT"), new Employee("Pushpa", 40000d, "IT"));
		List<Employee> empData = empList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
				.limit(3).toList();
		System.out.println(empData);
	}
}
