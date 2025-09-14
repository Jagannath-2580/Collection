package com.nit.hk.practice;

import java.util.*;

public class EnumerationDemo {
	public static void main(String[] args) {
		Vector v= new Vector();
		for(int i=1;i<=10;i++)
		{
			v.addElement(i);
		}
		System.out.println(v);
		
		Enumeration c = v.elements();
		while (c.hasMoreElements()) {
			Integer I = (Integer) c.nextElement();
			
			if(I%2==0) {
			
				System.out.println(I);
			}
			
		}
		System.out.println(v);
	}
}