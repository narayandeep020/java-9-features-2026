package com.gfg;

import java.util.ArrayList;
import java.util.List;

public class Geeks2<T> {

	private List<T> topics = new ArrayList<>();

//	Using the @SafeVarargs annotation.
	
	@SafeVarargs
	public final void add(T... toAdd) {
		for (T topic : toAdd) {
			topics.add(topic);
		}
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void main(String[] args) {
		Geeks2 geek = new Geeks2();
		geek.add("OPPS", "COLLECTION", "EXCEPTION-HANDLING");
		System.out.println(geek.topics);
	}
}
