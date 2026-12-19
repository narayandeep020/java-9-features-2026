package com.techpoint;

abstract class Addition<T> {
	abstract T add(T n1, T n2);
}

public class AnonymousClassEx2 {

	public static void main(String[] args) {
		Addition<Integer> obj = new Addition<>() {

			@Override
			Integer add(Integer n1, Integer n2) {
				// TODO Auto-generated method stub
				return (n1 + n2);
			}
		};
		Integer sum = obj.add(20, 30);
		System.out.println("Addition of two numbers: " + sum);
	}
}
