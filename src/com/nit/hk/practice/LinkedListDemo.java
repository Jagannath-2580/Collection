package com.nit.hk.practice;
import java.util.*;

public class LinkedListDemo {

	public static void main(String[] args) {
		LinkedList L = new LinkedList();
		
		L.add("Jaga");
		L.add(30);
		L.add(null);
		L.add("Jaga");
		L.set(0,"Raja");
		L.add(0,"Somu");
		L.removeLast();
		L.addFirst("Rama");
		
		System.out.println(L);

	}

}
