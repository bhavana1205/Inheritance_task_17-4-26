package com.Inheritance_task;

public class Manger extends Employee{
	public void bonus() {
		int bonus=20000;
		int total=bonus+salary;
		System.out.println(total);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manger m=new Manger();
		m.bonus();

	}

}
