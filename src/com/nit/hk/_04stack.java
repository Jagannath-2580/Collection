package com.nit.hk;
import java.util.*;

public class _04stack {
	public static void main(String[] args) {
		Stack s=new Stack();
		s.push("A");
		s.push("B");
		s.push("C");
		System.out.println(s);    //[A,B,C]
		System.out.println(s.search("A"));    //3    - return offset if the element is available otherwise return -1
		System.out.println(s.search("Z"));    //-1
		
		s.pop();
		System.out.println(s);     //[A,B]  - to remove and return top of the stack
		
		s.peek();
		System.out.println(s);     //[A,B]  - to return top of the stack without removal
		
	}

}
