package com.codegnan.controlstatements;

import java.util.Scanner;

public class CanteenSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int teaPrice=10,coffeePrice=15,samosaPrice=20;
		int teaQty=0,coffeeQty=0,samosaQty=0;
		int choice;
		double taxRate=0.05;
		do {
			System.out.println("||========canteen menu======||");
			System.out.println("1.view menu");
			System.out.println("2.order items");
			System.out.println("3.view bill");
			System.out.println("4.checkout and exit");
			System.out.println("Enter your choice:");
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("---Menu---");
				System.out.println("1.Tea - $"+teaPrice);
				System.out.println("2.coffee price - $"+coffeePrice);
				System.out.println("3.samosa price - $"+samosaPrice);
				break;
			case 2:
				System.out.println("Enter item number to order(1-3)");
				int item=sc.nextInt();
				System.out.println("enter quantity:");
				int qty=sc.nextInt();
				if(qty<=0) {
					System.out.println("quntity must be greater than 0");
					break;
				}
				switch(item) {
				case 1:
					teaQty+=qty;
					System.out.println(qty+" tea(s) Added");
					break;
				case 2:
					coffeeQty+=qty;
					System.out.println(qty+" coffee(s) Added");
					break;
				case 3:
					samosaQty+=qty;
					System.out.println(qty+" samosas(s) Added");
					break;
					default:
						System.out.println("invalid ite number. please choose between 1-3");
						break;
				}
				break;
			case 3:
				int teaTotal=teaQty*teaPrice;
				int coffeeTotal=coffeeQty*coffeePrice;
				int samosaTotal=samosaQty*samosaPrice;
				int subTotal=teaTotal+coffeeTotal+samosaTotal;//subTotal like without tax
				double tax=subTotal*taxRate;//tax rate on subTotal
				double grandTotal=subTotal+tax;
				System.out.println("----Bill---");
				if(teaQty>0) {
					System.out.println("Tea x"+teaQty+"=$ "+teaTotal);
				}if(coffeeQty>0) {
					System.out.println("Coffee x"+coffeeQty+"=$ "+coffeeTotal);
				}if(samosaQty>0) {
					System.out.println("samosa x"+samosaQty+"=$ "+samosaTotal);
				}
				if(subTotal==0) {
					System.out.println("No items orded yet");
				}else {
					System.out.println("SubTotal = "+subTotal);
					System.out.println("Tax (5%) = "+tax);
					System.out.println("Grand Total = "+grandTotal);
				}
				break;
				default:
					System.out.println("invalid choice .please enter a number between 1-4");
					break;
			}

		}while(choice!=4);
		sc.close();
	}

}
