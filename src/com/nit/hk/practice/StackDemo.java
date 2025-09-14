package com.nit.hk.practice;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack s = new Stack();
		s.push("X");
		s.push("Y");
		s.push("Z");
		System.out.println(s);
		System.out.println(s.search("X"));
		System.out.println(s.search("A"));


		
	}

}
