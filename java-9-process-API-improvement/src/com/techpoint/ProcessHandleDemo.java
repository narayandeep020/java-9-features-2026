package com.techpoint;

import java.time.Instant;

public class ProcessHandleDemo {

	public static void main(String[] args) throws Exception {

		Process process = new ProcessBuilder("notepad.exe").start();

		ProcessHandle handle = process.toHandle();
		System.out.println("PID: " + handle.pid());

		ProcessHandle.Info info = handle.info();
		System.out.println("Command: " + info.command().orElse("Unknown"));

		System.out.println("Started At: " + info.startInstant().orElse(Instant.now()));

		System.out.println("User: " + info.user().orElse("Unknown"));

		handle.onExit().thenRun(() -> System.out.println("Notepad closed"));

		process.waitFor();

		System.out.println("Close Notepad manually..");
	}
}
