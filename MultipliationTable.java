package com.codegnan.controlstatements;

import java.util.Scanner;

public class MultipliationTable {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int num=sc.nextInt();
		int temp;
		for(int i=1;i<=20;i++) {
			temp=num*i;
			System.out.println(num+"*"+i+"="+temp);
		}
		sc.close();
	}

}
