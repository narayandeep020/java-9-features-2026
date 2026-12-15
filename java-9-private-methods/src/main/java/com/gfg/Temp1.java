package com.gfg;

//Interfaces Before Java 8

interface TempI {
	void method(int n); // only one abstract method
}

public class Temp1 implements TempI {

	@Override
	public void method(int n) {
		if (n % 2 == 0) {
			System.out.println("java-9-feature");
		} else {
			System.out.println("JAVA-9-FEATURE");
		}

	}

	public static void main(String[] agrs) {
		TempI in1 = new Temp1();
		TempI in2 = new Temp1();

		in1.method(4);
		in2.method(3);
	}
}
