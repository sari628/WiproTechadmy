package wiproTechademy;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Integer, String> employee = new TreeMap();
		
		employee.put(101, "Vinay");
		employee.put(102, "Sony");
		employee.put(103, "Diya"); 
		employee.put(104, "Sonali");
		System.out.println(employee);

	}

}
