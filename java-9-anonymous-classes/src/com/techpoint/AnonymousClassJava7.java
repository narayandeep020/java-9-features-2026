package com.techpoint;

abstract class Demo<T> {
	abstract T getValue();
}

public class AnonymousClassJava7 {

	public static void main(String[] args) {
//		Java 7 introduced the diamond operator (<>), 
//		it could not be used with anonymous inner classes
		Demo<String> demo = new Demo<String>() {

			@Override
			String getValue() {
				return "Hello-Java-9";
			}
		};
		String st = demo.getValue();
		System.out.println(st);
	}
}
