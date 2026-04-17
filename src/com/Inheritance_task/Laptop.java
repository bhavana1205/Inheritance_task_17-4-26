package com.Inheritance_task;

public class Laptop extends Computer{
	public void showModel() {
		System.out.println("Model: XPS 15");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Laptop lp=new Laptop();
		lp.showBrand();
		lp.showModel();
	}

}
