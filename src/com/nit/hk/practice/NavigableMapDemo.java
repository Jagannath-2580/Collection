package com.nit.hk.practice;

import java.util.TreeMap;

public class NavigableMapDemo {
	public static void main(String[] args) {
		TreeMap<String,String>  t = new TreeMap<String, String>();
		
		t.put("b", "BANANA");
		t.put("c", "CAT");
		t.put("a", "APPLE");
		t.put("d", "DOG");
		t.put("g", "GUN");
		
		System.out.println(t);
		System.out.println(t.ceilingKey("c"));
		System.out.println(t.higherKey("e"));
		System.out.println(t.floorKey("e"));
		System.out.println(t.lowerKey("e"));
		System.out.println(t.pollFirstEntry());
		System.out.println(t.pollLastEntry());
		System.out.println(t.descendingMap());
		System.out.println(t);

		
	}

}
