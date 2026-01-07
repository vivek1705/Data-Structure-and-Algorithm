package CollectionFramework;

import java.util.ArrayList;


public class ArrayLists {
    
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<Integer>();

        //add element 
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);

        //get element
        int element = list.get(0);
        System.out.println(element);

        //add element in between
        list.add(0,1);
        System.out.println(list);

        //set element (set specific element in specific index)
        list.set(3,5);
        System.out.println(list);

        //delete 
        list.remove(3);
        System.out.println(list);

        //size
        int size = list.size();
        System.out.println(size);

        //loops
        for(int i=0; i<list.size(); i++)
        {
            System.out.print(list.get(i) + " ");
        }

    }
}
