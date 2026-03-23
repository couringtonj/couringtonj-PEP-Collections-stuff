

import java.util.*;

public class hash1 {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Apple",1);
        map.put("Banana",2);
        map.put("Cherry",3);
        map.put("Date",4);
        map.put("Elderberry",5);

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }
        map.remove("Apple");

    for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }
    }}