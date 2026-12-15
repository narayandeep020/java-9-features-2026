package com.gfg;

//Java 8 Interface Changes

interface TempII {
	void div(int a, int b); // one abstract method

	// one default method
	default void add(int a, int b) {
		System.out.println("Answer by default method = " + (a + b));
	}

	// one static method
	static void multi(int a, int b) {
		System.out.println("Answer by static method = " + (a * b));
	}
}

public class Temp2 implements TempII {

	@Override
	public void div(int a, int b) {
		System.out.println("Answer by abstract method = " + (a / b));

	}

	public static void main(String[] args) {
		TempII in = new Temp2();

		in.add(6, 4);
		in.div(16, 4);
		TempII.multi(6, 6);
	}

}
