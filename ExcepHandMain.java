package Exp7;

import java.util.Scanner;
import java.util.InputMismatchException;

public class ExcepHandMain {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("--2117250020127--");
		System.out.println("V Harishankaran");
		try {
			int a=sc.nextInt();
			int b=sc.nextInt();
			if(a==0 && b==0) {
				System.out.println("Error:Division by zero is not allowed");
			}
			else if(a!=0 && b==0) {
				System.out.println("Cannot divide by zero");
			}
			else if(a!=0 && b!=0) {
				System.out.println("Quotient="+(a/b));
			}
			else {
				System.out.println("Result="+a/b);
			}
		}
		catch(ArithmeticException e) {
			System.out.println("Exception:/ by zero");
		}
		catch(InputMismatchException e) {
			System.out.println("Invalid Input");
		}
		finally {
			System.out.println("Program execution completed");
		}
		sc.close();
	}
}


