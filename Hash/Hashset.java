package Hash;

import java.util.HashSet;
import java.util.Iterator;

public class Hashset {

    public static void main(String args[]) {

        // creating hashset of name set
        HashSet<Integer> set = new HashSet<>();

        // Add
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1);

        // Size
        System.out.println("size of set is : " + set.size());

        // Print all elements
        System.out.println("Set Elements are : " + set);

        // Search
        if (set.contains(1)) {
            System.out.println("present");
        }

        if (!set.contains(6)) {
            System.out.println("absent");
        }

        // Delete
        set.remove(1);
        if (!set.contains(1)) {
            System.out.println("absent");
        }

        // Iteration - HashSet does not have an order
        set.add(0);

        // Iterator : used to treverse elements from set
        Iterator it = set.iterator();

        while (it.hasNext()) {
            System.out.print(it.next() + ", ");
        }
        System.out.println();

        // isEmpty
        if (!set.isEmpty()) {
            System.out.println("set is not empty");
        }
    }
}
