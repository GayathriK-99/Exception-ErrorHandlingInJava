package exceptionAndErrorHandling;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

public class TreemapProgram {

	public static void main(String[] args) {
		
		
		TreeMap<Integer, String> employees = new TreeMap<>();
		
		employees.put(103, "John");
        employees.put(101, "Alice");
        employees.put(104, "David");
        employees.put(102, "Bob");
        
        System.out.println("Employees in TreeMap (sorted by ID): " + employees);
        
        List<String> names = new ArrayList<>(employees.values());
        Collections.sort(names);
        
        System.out.println("Employee Names in Alphabetical Order:");
        for (String name : names) {
            System.out.println(name);
        }

	}

}
