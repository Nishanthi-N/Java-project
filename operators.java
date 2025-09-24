package com.p1;
import java.util.Scanner;
public class operators {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the a value=");
		int a =sc.nextInt();
		System.out.println("enter the b value=");
		int b =sc.nextInt();
		int c=a+(~b);
		System.out.println("c value is:"+c);
		int d=a^b;
		System.out.println("d value is:"+d);
	}

}
