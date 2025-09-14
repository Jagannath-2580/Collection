package com.nit.hk;
import java.util.*;

public class _03vector {

	public static void main(String[] args) {
		Vector v=new Vector();
		System.out.println(v.capacity());    //10
		for(int i=0;i<10;i++) {
			v.addElement(v);
		}
		System.out.println(v.capacity());      //10
		v.addElement(v);
		
		System.out.println(v.capacity());       //20
		

	}

}
