package com.Inheritance_task;

public class student extends Person{
	public student() {
		super("Bhavana");
		System.out.println("\"Student object created");
	}
	public static void main(String[] args) {
		student s=new student();
	}

}
