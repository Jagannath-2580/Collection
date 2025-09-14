package com.nit.hk.practice;
import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo2 {

    public static void main(String[] args) {
        
        ArrayList list1 = new ArrayList();
        list1.add("A");
        list1.add("B");
        System.out.println(list1);
        
        ArrayList list2 = new ArrayList();
        list2.add("X");
        list2.add("Y");
        
        list1.add(list2);
        System.out.println(list1);
        
        list1.addAll(list2);
        System.out.println( list1);
        
      
        list1.add(1, "Z");
        System.out.println( list1);
        
        ArrayList list3 = new ArrayList<>();
        list3.add("P");
        list3.add("Q");
        
        list1.addAll(2, list3); 
        System.out.println( list1);
    }
}
