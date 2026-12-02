package com.nit.streams;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Find_the_second_highest_salary_from_employees {

	public static void main(String[] args) {
		List<Employee> empList = List.of(new Employee("Naveen", 50000d, "HR"), new Employee("ABC", 50000d, "HR"),
				new Employee("Shankar", 60000d, "IT"), new Employee("Pushpa", 40000d, "IT"));
		Optional<Employee> emp = empList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()
				.thenComparing(Comparator.comparing(Employee::getEname))).skip(1).findFirst();
		System.out.println(emp);
	}
}
