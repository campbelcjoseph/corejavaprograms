package methodpack;

import java.util.Scanner;

class StudentDetails {
	String name;
	double[] marks;

	public StudentDetails(String name, double[] marks) {

		this.name = name;
		this.marks = marks;
	}

	double sum() {
		double total = 0;
		for (double mark : marks) {
			total += mark;

		}
		return total;
	}

	double average() {
		double avg = sum() / marks.length;
		return avg;
	}

	void displayDetails() {

		boolean pass = true;
		for (double mark : marks) {
			if (mark < 35) {
				pass = false;
				break;
			}
		}

		System.out.println("Display details of " + name);

		System.out.println("=============================");
		System.out.println("Total marks of " + name + " = " + sum());
		System.out.println("Average =" + average());

		if (pass) {
			System.out.println(name + " is full pass");

			if (sum() <= 500 && sum() > 450) {
				System.out.println(name + " got A grade");
			} else if (sum() <= 450 && sum() > 400) {
				System.out.println(name + " got B grade");
			} else if (sum() <= 400 && sum() > 350) {
				System.out.println(name + " got c grade");
			} else if (sum() <= 350 && sum() > 300) {
				System.out.println(name + " got d grade");
			} else {
				System.out.println(name + " got P grade");
			}

		} else {
			System.out.println(name + " is fail");
		}

	}

}

public class ExamResult {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the name of student 1:");
		String nameOne = sc.next();
		// System.out.println("Enter the size of array:");
		// int n = sc.nextInt();

		System.out.println("Enter Marks of student one:");
		double[] marks1 = new double[5];

		for (int i = 0; i < 5; i++) {
			marks1[i] = sc.nextDouble();
		}

		StudentDetails stuOne = new StudentDetails(nameOne, marks1);

		System.out.println("Enter the name student Two:");
		String nameTwo = sc.next();
		// System.out.println("Enter the size of array:");
		// int m = sc.nextInt();

		System.out.println("Enter Marks of Student Two:");
		double[] marks2 = new double[5];

		for (int i = 0; i < 5; i++) {
			marks2[i] = sc.nextDouble();
		}

		StudentDetails stuTwo = new StudentDetails(nameTwo, marks2);

		stuOne.displayDetails();
		System.out.println();
		stuTwo.displayDetails();

		sc.close();

	}

}
