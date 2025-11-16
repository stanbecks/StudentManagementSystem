package com.studentapp;

public class Main {

	// String[] args <- runtime argument
	public static void main(String[] args) {
		System.out.println("*********** Student Management System ***********");
		System.out.println("*********** Welcome ***********");

		Student s1;

		// s1 = new Student("Kajal", 22, "S1");
		s1 = new Student("Stanley Heng", 19, "S-111");
		
		s1.enrollCourse("Java");
		s1.enrollCourse("Devops");
		s1.enrollCourse("Dsa");
		s1.enrollCourse("Jav2");
		
		s1.printStudentInfo();
		//System.out.println(s1);
		
		Student s2 = new Student("Jack",20, "S-112");
		s2.enrollCourse("Java");
		//System.out.println(s2);
		s2.printStudentInfo();
		
		Student s3 = new Student("Lydia",22, "S-113");
		s3.enrollCourse("Dsa");
		//System.out.println(s3);
		s3.printStudentInfo();

	}

}
