package com.nit.hk.practice;

import java.util.HashMap;

public class WeakHashMapDemo {

	public static void main(String[] args) throws InterruptedException {
		HashMap m = new HashMap();
		Temp t = new Temp();
		m.put(t,"Jaga");
		System.out.println(m);
		
		t=null;
		System.gc();
		Thread.sleep(5000);
		System.out.println(m);
	}

}


