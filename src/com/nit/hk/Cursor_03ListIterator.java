package com.nit.hk;
import java.util.*;

public class Cursor_03ListIterator {
	public static void main(String[] args) {
		LinkedList l = new LinkedList();
		l.add("a");
		l.add("b");
		l.add("c");
		l.add("d");
		System.out.println(l);
		
		ListIterator itr = l.listIterator();
		while(itr.hasNext())
		{
			String s = (String) itr.next();
			
			if(s.equals("b"))
			{
				itr.remove();
			}
			else if(s.equals("c"))
			{
				itr.add("cc");
			}
			else if(s.equals("d"))
			{
				itr.set("ddd");
			}
		}
		
		System.out.println(l);
		
	}

}
