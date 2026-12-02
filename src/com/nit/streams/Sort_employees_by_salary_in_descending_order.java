package com.nit.streams;

import java.util.Comparator;
import java.util.List;

public class Sort_employees_by_salary_in_descending_order {

	public static void main(String[] args) {
		List<Employee> empList = List.of(new Employee("Naveen", 50000d, "HR"), new Employee("ABC", 50000d, "HR"),
				new Employee("Shankar", 60000d, "IT"), new Employee("Pushpa", 40000d, "IT"));

		List<Employee> result = empList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).toList();
		result.forEach(System.out::println);
	}
}
