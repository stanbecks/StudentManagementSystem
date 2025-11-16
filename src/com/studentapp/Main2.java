package com.studentapp;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.management.RuntimeErrorException;

public class Main2 {

	// static variable can be accessed in static method
	private static List<Student> studentList;

	// String[] args <- runtime argument
	public static void main(String[] args) {
		System.out.println("*********** Student Management System ***********");
		System.out.println("*********** Welcome ***********");

		studentList = new ArrayList<Student>(); // create a list to store student objects

		Student s1;

		// s1 = new Student("Kajal", 22, "S1");
		s1 = new Student("Stanley Heng", 19, "S-111");

		s1.enrollCourse("Java");
		s1.enrollCourse("Devops");
		s1.enrollCourse("Dsa");
		s1.enrollCourse("Jav2");

		Student s2 = new Student("Jack", 20, "S-112");
		s2.enrollCourse("Java");

		Student s3 = new Student("Lydia", 22, "S-113");
		s3.enrollCourse("Dsa");

		// add student objects to studentList
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);

		Student result = findStudentById("S-118");
		System.out.println("Search result is: " + result);
		
		sortByName();

	}

	private static void sortByName() {
		//with lambda expression
		Comparator<Student> studentNameComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());
			
		/*
		new Comparator<Student>() {
			
			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		};
		*/
		
		Collections.sort(studentList, studentNameComparator);
		System.out.println("Sorted student list: " +studentList);
		
	}

	public static Student findStudentById(String studentId) {
		
		Student result = null; // explicit initialization, cos local variable not initialize implicitly
		try {
		result = studentList
		.stream()
		.filter(a -> a.getStudentId().equalsIgnoreCase(studentId))
		.findFirst()
		.orElseThrow(() -> new RuntimeException("No data found !"));
		}
		catch (RuntimeException e) {
			System.err.println("Student with ID " +studentId+ " not found!");
		}
		return result;
		//System.out.println(result);
	}

}
