package exceptionAndErrorHandling;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListToArrayConversion {

	public static void main(String[] args) {
		
		List<String> MyFriendsList = new ArrayList<>();
		
		MyFriendsList.add("Janitha");
		MyFriendsList.add("Suja");
		MyFriendsList.add("Varshini");
		MyFriendsList.add("Vinitha");
		MyFriendsList.add("Reena");
		MyFriendsList.add("Geetha");
		
		System.out.println("Friends List contains " +  MyFriendsList);
		
		String[] MyFriedsArray = MyFriendsList.toArray(new String[0]);
		System.out.println("Friends Array contains: "+ Arrays.toString(MyFriedsArray) );
		try
		{
			for(int i =0; i<= MyFriedsArray.length;i++)
			{
				System.out.println("Friend " + i+1 + " " + MyFriedsArray[i]);
			}	
		}
		catch (ArrayIndexOutOfBoundsException ae) {
			
			System.out.println("ArrayIndexOutOfBoundsException Handled");
		}
		
		

	}

}
