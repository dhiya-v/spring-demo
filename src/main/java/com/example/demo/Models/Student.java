package com.example.demo.Models;

public class Student {

	private int roll_no;
	private String name;
	private double mark;
	
	public Student( int roll_no,String name,double mark)
	{
		this.roll_no=roll_no;
		this.name=name;
		this.mark=mark;
	}
	
	public int getRoll_no() {
		return roll_no;
	}
	
	public String getName() {
		return name;
	}
	
	public double getMark() {
		return mark;
	}
}
