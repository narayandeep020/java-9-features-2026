package com.techpoint;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class ResourceJava9 {

	public static void main(String[] args) throws FileNotFoundException {

		FileOutputStream fos = new FileOutputStream("E:\\application_secret\\abc.txt");
		// Resource auto closable
		try (fos) {
			String greet = "Wellcome to java-9-feature";
			byte b[] = greet.getBytes();
			fos.write(b);
			System.out.println("File written success.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
