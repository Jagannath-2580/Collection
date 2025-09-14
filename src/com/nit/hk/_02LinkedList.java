package com.nit.hk;

import java.util.LinkedList;

public class _02LinkedList {
	public static void main(String[] args) {
		LinkedList l=new LinkedList();
		l.add("by");
		l.add(30);
		l.add(null);
		l.add("by");

		
		l.set(0,"Software");
		l.set(0,"venky");
		l.addFirst("jaga");
		l.removeLast();
		System.out.println(l);
	}

}
