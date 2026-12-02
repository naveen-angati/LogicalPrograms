package com.nit.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Partition_employees_by_salary_threshold {

	public static void main(String[] args) {
		List<Employee> empList = List.of(new Employee("Naveen", 50000d, "HR"), new Employee("ABC", 75000d, "HR"),
				new Employee("Shankar", 60000d, "IT"), new Employee("Pushpa", 40000d, "IT"),
				new Employee("Ravi", 90000d, "Finance"), new Employee("Priya", 30000d, "Finance"));

		double threshold = 60000;
		Map<Boolean, List<Employee>> empResult = empList.stream().collect(Collectors.partitioningBy(emp -> emp.getSalary() >= threshold));
		System.out.println("Employees earning above or equal to threshold: " + empResult.get(true));
		System.out.println();
		System.out.println("Employees earning below threshold: " + empResult.get(false));
	}

}
