package exceptionAndErrorHandling;

import java.util.Scanner;

public class DivisionException {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the first number : ");
		int num1= sc.nextInt();
		
		System.out.println("Enter the second number :");
		int num2 =sc.nextInt();
		
		try
		{
			float div = num1/num2;
			System.out.println("The division of two numbers is : " + div);
		}
		catch (Exception e) {
		
			System.out.println("Number cannot be divided by zero");
		}
	}

}
