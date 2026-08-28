package com.example.javaclass;

public class Employee {
 String name;//member variables
 double salary;
 public Employee() {
	 System.out.println("Hello from constructor");
 }
 
 public Employee(String name , int salary) {
	 this.name=name;
	 this.salary=salary;
 }
}
