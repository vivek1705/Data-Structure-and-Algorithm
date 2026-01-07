package Hash;

import java.util.*;

public class Hashmap {

   public static void main(String args[]) {

       //Creation
       HashMap<Integer, String> map = new HashMap<>();

       //Insertion
       map.put(10, "Sachin");
       map.put(11, "Virat");
       map.put(12, "Rohit");
       map.put(15, "Rahul");
       System.out.println(map);

       //Searching
       if(map.containsKey(20)) {
           System.out.println("key is present in the map");
       } else {
           System.out.println("key is not present in the map");
       }

       // to get value of key use .get()
       System.out.println(map.get(15)); //key exists
       System.out.println(map.get(20)); //key doesn't exist

       //Iteration (1)
       for( Map.Entry<Integer, String> e : map.entrySet()) {
           System.out.println(e.getKey());
           System.out.println(e.getValue());
       }

       //Iteration (2)
       Set<Integer> keys = map.keySet();
       for(Integer key : keys) {
           System.out.println(key+ " " + map.get(key));
       }

       //Removing
       map.remove(20);
       System.out.println(map);
   }
}

