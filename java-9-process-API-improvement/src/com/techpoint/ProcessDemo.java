package com.techpoint;

public class ProcessDemo {

	public static void main(String[] args) throws Exception {

		Process process = new ProcessBuilder("notepad.exe").start();
		System.out.println("PID:" + process.pid());

		ProcessHandle handle = process.toHandle();
		System.out.println(handle.info().command().orElse("Unknown"));

		handle.onExit().thenRun(() -> System.out.println("Process Finished"));

		Thread.sleep(10000);
		process.destroy();
	}

}
