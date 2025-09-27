package exceptionAndErrorHandling;

import java.util.Scanner;

public class ArrayAndStringExceptionHandling {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Total number of students : ");
		int num = sc.nextInt();
		String names[]= new String[num];
		try
		{
		
			for(int i=0;i<=num; i++)
			{
				System.out.println("Enter Student Name " + i+1 +" : " );
				names[i]= sc.nextLine();
				try
				{
					for (int j=0;j<=names[i].length();i++)
					{
						System.out.println(names[i].charAt(9));
					}
						
				}
				catch (StringIndexOutOfBoundsException e) {
					
					System.out.println("StringIndexOutOfBoundsException Handled");
				}
				
			}
			System.out.println("The students are : " + names );
		
		}
		catch (ArrayIndexOutOfBoundsException ae) {
			
			System.out.println("ArrayIndexOutOfBoundsException Handled");
		}
		

	}

}
