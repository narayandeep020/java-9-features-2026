package com.gfg;
public class Demo {

    public static void main(String[] args)
    {
        ProcessHandle ph = ProcessHandle.current();
        long id = ph.pid();
        System.out.println("Id of the current process is : " + id);
    }
}