package com.nit.hk.practice;

public class Temp {
	public String toString() {
		return "temp";
		
	}
	
	public void finalize() {
		System.out.println("finalize() called");
	}

}
