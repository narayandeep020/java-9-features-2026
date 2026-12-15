package com.techpoint;

//Private Static Method in Interface from Java 9

interface MathOperations {
	static int square(int number) {
		return calculate(number);
	}

	static int cube(int number) {
		return calculate(number) * number;
	}

	private static int calculate(int number) {
		System.out.println("Performing calculation for: " + number);
		return number * number;
	}
}

public class MathApp {

	public static void main(String[] args) {
		System.out.println("Square of 5: " + MathOperations.square(5));
		System.out.println("Cube of 3: " + MathOperations.cube(3));
	}
}
