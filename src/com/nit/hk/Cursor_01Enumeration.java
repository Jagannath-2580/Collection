//We can apply Enumeration concept for only legacy classes & it is not a Universal cursor
//We can create enumeration object by using Elements() of Vector class
//By using enumeration we can get only read access and we can't perform remove operation 
package com.nit.hk;

import java.util.*;

public class Cursor_01Enumeration {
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
			
			if(I%2==0)
			{
				System.out.println(I);
			}
			/*else
			{
				System.out.println(I+" will be removed");
				v.remove(I);
				System.out.println(v);
			}*/
			
		}
			
	}

}
