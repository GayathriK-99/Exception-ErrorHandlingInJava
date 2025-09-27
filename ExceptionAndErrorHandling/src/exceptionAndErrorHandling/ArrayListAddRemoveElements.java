package exceptionAndErrorHandling;

import java.util.ArrayList;
import java.util.List;

public class ArrayListAddRemoveElements {

	public static void main(String[] args) {
		
		//To create List 
		List<String> fruitsList = new ArrayList<>();
		
		//To add elements to the List
		fruitsList.add("Mango");
		fruitsList.add("Banana");
		fruitsList.add("Apple");
		fruitsList.add("Jackfruit");
		fruitsList.add("PineApple");
		
		//To Print Elements in the List 
		System.out.println("Elements in the list are : " + fruitsList);
		
		//To remove one elements
		boolean removeelement = fruitsList.remove("PineApple");
		System.out.println("Elemennt removed ? " + removeelement);
		System.out.println("Elements after removed :" + fruitsList);
		
		//To remove all Elements from the list 
		
		fruitsList.clear();
		System.out.println("Elements after Clearing  :" + fruitsList);

	}

}
