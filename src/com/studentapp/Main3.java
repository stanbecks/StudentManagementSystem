package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import javax.management.RuntimeErrorException;

public class Main3 {

	// static variable can be accessed in static method
	private static List<Student> studentList;

	private static Scanner scanner;

	// String[] args <- runtime argument
	public static void main(String[] args) {
		System.out.println("*********** Student Management System ***********");
		// System.out.println("*********** Welcome ***********");
		studentList = new ArrayList<Student>();

		// Reading input from the terminal
		scanner = new Scanner(System.in);

		while (true) {
			System.out.println("*********** Welcome ***********");
			System.out.println("Select and option ...");
			System.out.println("1. Register a student");
			System.out.println("2. Find a student with studentId");
			System.out.println("3. List all student information");
			System.out.println("4. List student information in sorted order");
			System.err.println("5. Exit");

			int option = scanner.nextInt();

			switch (option) {
			case 1:
				enrollStudent(scanner);
				break;
			case 2:
				findStudentById(scanner);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName();
				break;
			case 5:
				exit();
				break;

			default:
				System.out.println("Invalid option... please enter 1 to 5");

			}
		}

	}

	private static void exit() {
		System.out.println("Bye!");
		System.exit(0);

	}

	private static void printAllStudentData() {

		if (studentList.size() > 0) {

			System.out.println("============== Print all student details ==============");
			for (Student student : studentList) {
				student.printStudentInfo();
			}

			System.out.println("=======================================================");
		} else {
			System.err.println("Student list is empty!");
		}

	}

	private static void findStudentById(Scanner scanner2) {

		Student studentFound = null; // explicit initialization, cos local variable not initialize implicitly
		System.out.println("Enter to student ID");
		String studentId = scanner2.next();

		try {
			studentFound = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No data found !"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found!");
		}
		studentFound.printStudentInfo();

	}

	private static void enrollStudent(Scanner scanner2) {
		System.out.println("Enter the student name");
		String studentName = scanner2.next();

		System.out.println("Enter the student age");
		int studentAge = scanner2.nextInt();

		System.out.println("Enter the student Id");
		String studentId = scanner2.next();

		Student newStudent = new Student(studentName, studentAge, studentId);
		studentList.add(newStudent);

		while (true) {
			System.out.println("Enter the course to be enrolled! Type Done to exit!");
			String courseName = scanner2.next();
			if (courseName.equalsIgnoreCase("done")) {
				break;
			}
			newStudent.enrollCourse(courseName);
		}

		newStudent.printStudentInfo();
	}

	private static void sortByName() {
		// with lambda expression
		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

		/*
		 * new Comparator<Student>() {
		 * 
		 * @Override public int compare(Student o1, Student o2) { // TODO Auto-generated
		 * method stub return o1.getName().compareTo(o2.getName()); } };
		 */

		Collections.sort(studentList, studentNameComparator);
		//System.out.println("Sorted student list: " + studentList);
		printAllStudentData();

	}

	public static Student findStudentById(String studentId) {

		Student result = null; // explicit initialization, cos local variable not initialize implicitly
		try {
			result = studentList.stream().filter(a -> a.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No data found !"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found!");
		}
		return result;
		// System.out.println(result);
	}

}
