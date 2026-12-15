package com.seleniumpractice;

import java.util.Scanner;

public class Trycatchblockexceptionhandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
			
			Scanner scanner = new Scanner(System.in);
			System.out.println("Enter first number:");
			int a = scanner.nextInt();
			System.out.println("Enter second number:");
			int b = scanner.nextInt();
			scanner.close();
			
			try {
				int c = a/b;
				System.out.println(c);
			}catch(ArithmeticException e) {
				System.out.println("Exception got handled here");
			}
			
			System.out.println("End of this program.");

	}

}
