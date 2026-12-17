package com.techpoint;

public class AllProcessesDemo {

	public static void main(String[] args) {

		ProcessHandle.allProcesses().forEach(process -> System.out.println(process.pid()));

	}
}