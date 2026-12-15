package com.techpoint;

import java.io.FileOutputStream;

public class ResourceJava7 {

	public static void main(String[] args) {
		// Resource auto closable
		try (FileOutputStream fos = new FileOutputStream("E:\\application_secret\\xyz.txt");) {
			String greet = "Wellcome to java-tpoint-tech";
			byte b[] = greet.getBytes();
			fos.write(b);
			System.out.println("File written success.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
