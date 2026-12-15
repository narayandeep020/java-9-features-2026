package com.techpoint;

import java.util.ArrayList;
import java.util.List;

public class SafeVarUse {
	// Applying @SaveVarargs annotation
	@SafeVarargs
	private void display(List<String>... products) {
		for (List<String> product : products) {
			System.out.println(product);
		}
	}

	public static void main(String[] args) {
		SafeVarUse p = new SafeVarUse();
		List<String> list = new ArrayList<>();
		list.add("Laptop");
		list.add("Tablet");
		list.add("Phone");
		p.display(list);
	}
}
