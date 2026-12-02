package com.nit.streams;

public class Employee {

	private String ename;
	private Double salary;
	private String edepartment;

	public Employee(String ename, Double salary, String edepartment) {
		this.ename = ename;
		this.salary = salary;
		this.edepartment = edepartment;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public String getEdepartment() {
		return edepartment;
	}

	public void setEdepartment(String edepartment) {
		this.edepartment = edepartment;
	}

	@Override
	public String toString() {
		return "Employee [ename=" + ename + ", salary=" + salary + ", edepartment=" + edepartment + "]";
	}
	
	

}
