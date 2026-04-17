package com.Inheritance_task;

public class Car extends Vehicle{
	public void speed() {
		System.out.println("Car is moving at 80 km/hr");
	}
	public static void main(String[] args) {
		Car car=new Car();
		car.speed();
		car.run();

	}

}
