package com.studentapp;

//import java.security.KeyStore.TrustedCertificateEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
// instance variables always private
// and needs to be initialized in the constructor
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	// constructor
	public Student(String name, int age, String studentId) {
		super(); // calling parent class constructor, in this case no parent class then will be
					// implicit parent super class obj
		// this keyword, to differentiate local var and instance var when they have same
		// names, so is refer to instance var

		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			// initialize courses, create obj of ArrayList
			courses = new ArrayList<String>();
		}
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
			if (!courses.contains(course)) { // contains() is checking if certain object is part of Arraylist
				courses.add(course);
				System.out.println("Student is enrolled to " + course + " successfully !!");

			} else {
				System.err.println("Student is already enrolled to the course " + course);

			}
		}

	}

	public void printStudentInfo() {
		System.out.println("============= Student Information =============");
		System.out.println("Student Name: " + name);
		System.out.println("Student Age: " + age);
		System.out.println("Student Id: " + studentId);
		System.out.println("Enrolled for: " + courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	// Validation methods
	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid age!!! Age needs to be between 19 and 35.");
			return false;
		}
	}

	public boolean validateName(String name) {
		// example kajal
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Name!!! Please enter alphabets only!");
			return false;
		}
	}

	public boolean validateStudentId(String studentId) {
		String studentIdRegex = "S-[0-9]+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMaterMatcher = studentIdPattern.matcher(studentId);

		if (studentIdMaterMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid student ID");
			return false;
		}
	}

	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("Devops")) {
			return true;
		} else {
			System.err.println("Invalid Course. Please choose only [Java, DSA, Devops]");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}
	
	
}
