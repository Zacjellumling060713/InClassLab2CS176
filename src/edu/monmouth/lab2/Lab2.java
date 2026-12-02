package edu.monmouth.lab2;

import java.util.ArrayList;
import java.util.Arrays;

public class Lab2 {

	public static void main(String[] args) {
		// Instance variables
		final int ARRAY_SIZE = 10;
		final int FIRST_VALUE = 100;
		final int NEW_SIZE = 5; 
		final int STUDENT_SIZE = 5;
		int greatestAge = 0;
		int index = 0;
		int smallest = 100000000; // Initiating a variable to store the smallest value with a very large value
		
		
		// 5
		int[] first = new int[ARRAY_SIZE];
		
		// 6
		Arrays.fill(first, FIRST_VALUE);
		
		// 7
		for (int i = 0; i < first.length; i++) {
			first[i] = first[i] + i;
		}
		
		// 8
		int[] second = Arrays.copyOf(first, NEW_SIZE);
		
		// 9
		System.out.println("Printing the second array: ");
		System.out.println(Arrays.toString(second));
		
		
		
		// 10
		Student student1 = new Student("Zac", 20);
		Student student2 = new Student("Juri", 21);
		Student student3 = new Student("Eddie", 19);
		Student student4 = new Student("Jeppe", 48);
		Student student5 = new Student("Kiwi", 16);
		
		// 11 
		Student[] students = new Student[STUDENT_SIZE];
		
		// 12
		students[0] = student1;
		students[1] = student2;
		students[2] = student3;
		students[3] = student4;
		students[4] = student5;
		
		// 13
		System.out.println("\nPrinting the students array: ");
		System.out.println(Arrays.toString(students));
		
		
		
		// 14
		ArrayList<Integer> intList = new ArrayList<>();
		
		// 15
		for (int i = 0; i < first.length; i++) {
			intList.add(i, first[i]);
		}
		
		// 16
		System.out.println("\nPrinting all the elements in the intList: ");
		for (Integer value : intList) {
			System.out.println(value);
		}
		
		// 17
		for (Integer value : intList) {
			if ((int)value < smallest) {
				smallest = (int)value;
			}
		}
		System.out.println("\nPrinting the value of the smallest element in intList: ");
		System.out.println("Index: " + intList.indexOf(smallest) + "\nValue: " + smallest );
		
		
		
		
		// 18
		ArrayList<Student> studentList = new ArrayList<>();
		
		
		// 19
		studentList.add(student1);
		studentList.add(student2);
		studentList.add(student3);
		studentList.add(student4);
		studentList.add(student5);
		
		// 20
		System.out.println("\nNumber of students in the studentList:");
		System.out.println(studentList.size());
		
		// 21
		for (Student student : studentList) {
			if (student.getAge() > greatestAge) {
				greatestAge = student.getAge();
				index = studentList.indexOf(student);
			}
		}
		
		System.out.println("\nStudent with the greatest age: ");
		System.out.println("Name: " + studentList.get(index).getName() + "\nAge: " + studentList.get(index).getAge());

		
		
	}

}
