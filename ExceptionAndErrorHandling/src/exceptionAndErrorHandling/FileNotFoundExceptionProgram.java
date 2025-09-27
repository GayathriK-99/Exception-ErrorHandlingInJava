package exceptionAndErrorHandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileNotFoundExceptionProgram {

	public static void main(String[] args) {
		

		        try {
		           
		            File file = new File("sample.txt"); 
		            Scanner sc = new Scanner(file);

	
		            while (sc.hasNextLine()) {
		                System.out.println(sc.nextLine());
		            }
		            sc.close();

		        } catch (FileNotFoundException e) {
		            
		            System.out.println("Error Message: " + e.getMessage());
		        }

		        System.out.println("Program continues...");
		    
		}


	}


