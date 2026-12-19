package com.techpoint;

abstract class Demo2<T> {
	abstract T show(T a, T b);
}

public class AnonymousClassEx1 {

	public static void main(String[] args) {

		// diamond operator is empty, compiler infer type 
		Demo2<String> demo2 = new Demo2<>() {

			@Override
			String show(String a, String b) {
				// TODO Auto-generated method stub
				return a + b;
			}

		};
		String st = demo2.show("Java ", "9 feature");
		System.out.println(st);
	}
}
