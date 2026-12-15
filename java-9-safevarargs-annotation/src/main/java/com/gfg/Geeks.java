package com.gfg;

import java.util.ArrayList;
import java.util.List;

public class Geeks<T> {

	private List<T> topics = new ArrayList<>();

//	Not using the @SafeVarargs annotation.

	public final void add(T... toAdd) {
		for (T topic : toAdd) {
			topics.add(topic);
		}
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void main(String[] args) {
		Geeks geek = new Geeks();
		geek.add("OOPS", "COLLECTION", "EXCEPTION-HANDLING");
		System.out.println(geek.topics);
	}
}
