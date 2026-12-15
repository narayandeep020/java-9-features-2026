package com.gfg;

//Private Methods in Java 9 Interfaces

interface TempIII {
	void mul(int a, int b); // abstract method

	// default method
	default void add(int a, int b) {
		sub(a, b);
		div(a, b);

		System.out.println("Answer by Default Method = " + (a + b));
	}

	// static method
	static void mod(int a, int b) {
		div(a, b);

		System.out.println("Answer by Static Method  = " + (a % b));
	}

	// private method
	private void sub(int a, int b) {

		System.out.println("Answer by Private Method = " + (a - b));
	}

	// private static method
	private static void div(int a, int b) {

		System.out.println("Answer by Private Static Method = " + (a / b));
	}
}

public class Temp3 implements TempIII {

	@Override
	public void mul(int a, int b) {

		System.out.println("Answer by Abstract Method = " + (a * b));

	}

	public static void main(String[] args) {
		TempIII in = new Temp3();

		in.mul(5, 2);
		in.add(4, 4);
		TempIII.mod(5, 3);
	}

}
