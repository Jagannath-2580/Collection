package com.nit.hk;

import java.util.*;  
class _02ArrayList{  
public static void main(String args[]){  
ArrayList<String> listData=new ArrayList<String>();
listData.add("Ravi"); 
listData.add("Vijay");  
listData.add("Ravi");  
listData.add("Ajay");  
System.out.println("hello"+listData);

//listData.clear();
//System.out.println(listData);
//Iterator itr=list.iterator();

for(int i=0;i<listData.size();i++) {
	
	System.out.println(listData.get(i));
	
}
/*while(itr.hasNext()){  
System.out.println(itr.next());  
} */
}  
}  
