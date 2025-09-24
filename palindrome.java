package com.p1;
import java.util.Scanner;
public class palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int sum=0;
	    System.out.println("enter the number");
	    int num=sc.nextInt();
	    while(num>0){
	      int c=num%10;
	      sum=sum*10+c;
	      num=num/10; 
	    }
	     System.out.println(sum);
	}
}
