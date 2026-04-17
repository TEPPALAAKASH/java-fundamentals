package com.javafundamental;

public class Task1 {
	String stdname;
	int stdid;
	int age;
	String gender;
	int maths;
	int english;
	int science;
	int social;
	

	public static void main(String[] args) {
		System.out.println("********student info 1*********");
		 Task1 std1 = new Task1();
		std1.stdname = "nivas";
		std1.stdid = 04;
		std1.age = 22;
		std1.gender = "M";
		std1.maths = 99;
		std1.english = 78;
		std1.science = 98;
		std1.social = 88;
		
		std1.akash();
		
		System.out.println("********student info 2***** "
				+ "*****");
		 Task1 std2 = new Task1();
		std2.stdname = "sravya";
		std2.stdid = 116;
		std2.age = 21;
		std2.gender = "F";

		std2.maths = 99;
		std2.english = 99;
		std2.science = 99;
		std2.social = 100;
		std2.akash();

		

	}

	public void akash() {
		int add = maths +english +science +social;
		int average = add / 4;

		System.out.println("student name:" +stdname);
		System.out.println("student id:" + stdid);
		System.out.println("student age:" +age);
		System.out.println("student gender:" +gender);
		System.out.println("sum of marks:" + add);
		System.out.println("average of marks:" + average);

	}

}
