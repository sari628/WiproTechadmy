package wiproTechademy;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapExample {

    public static void main(String[] args) {

        Map<Integer, String> employee = new HashMap<>();

        // 1️ put() – add elements
        employee.put(101, "Vinay");
        employee.put(102, "Sonali");
        employee.put(103, "Renu");

        System.out.println("Initial Map: " + employee);
        System.out.println("Employee 102: " + employee.get(102));
        System.out.println("Contains key 101? " + employee.containsKey(101));
        System.out.println("Contains value 'Renu'? " + employee.containsValue("Renu"));
        System.out.println("Size of map: " + employee.size());
        System.out.println("Is map empty? " + employee.isEmpty());
        Set<Integer> keys = employee.keySet();
        System.out.println("Keys: " + keys);

 
    }
}

