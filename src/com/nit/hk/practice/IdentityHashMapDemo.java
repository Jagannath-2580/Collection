package com.nit.hk.practice;
import java.util.*;

public class IdentityHashMapDemo {
	public static void main(String[] args) {
		//HashMap m = new HashMap();
		IdentityHashMap m = new IdentityHashMap();
		Integer i1= new Integer(10);
		Integer i2= new Integer(10);
		m.put(i1, "Jagannath");
		m.put(i2,"Behera");
		System.out.println(i1==i2);
		System.out.println(i1.equals(i2));
		System.out.println(m);

		
		
		
	}

}
