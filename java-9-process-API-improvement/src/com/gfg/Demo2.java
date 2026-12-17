package com.gfg;

public class Demo2 {

	public static void main(String[] args) {
		ProcessHandle ph = ProcessHandle.current();
		ProcessHandle.Info pinfo = ph.info();
		System.out.println("Complete process information is :" + pinfo);

		System.out.println("User of the process is : " + pinfo.user().get());
		System.out.println("Command used is : " + pinfo.command().get());

		System.out.println("Time of process starting is : " + pinfo.startInstant().get());
		System.out.println("Total CPU Duration is : " + pinfo.totalCpuDuration().get());
	}
}
