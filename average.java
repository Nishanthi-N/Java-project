package com.p1;
import java.util.Scanner;

public class average {
	public static void main(String[]args){
	Scanner sc=new Scanner(System.in);
	int length,breadth;
	System.out.println("Enter the dimensions");
	length=sc.nextInt();
	breadth=sc.nextInt();
	double area_rectangle=length*breadth;
	double area_triangle=0.5*length*breadth;
	System.out.println("Area of rectangle : "+area_rectangle);
	System.out.println("Area of triangle : "+area_triangle);
	sc.close();

}
}