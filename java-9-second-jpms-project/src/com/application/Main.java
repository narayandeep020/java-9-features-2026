package com.application;

import com.firstdemo.HelloWorld;

public class Main {

	public static void main(String[] args) {

		System.out.println("Second Module Stardted.....");

		HelloWorld.sayHello("Deep");

		int add = HelloWorld.addition(10, 20);
		System.out.println("\nAddition: " + add);

		int mul = HelloWorld.multiply(5, 4);
		System.out.println("Multiply: " + mul);

		System.out.println("Second Module Finished.");
	}

}
