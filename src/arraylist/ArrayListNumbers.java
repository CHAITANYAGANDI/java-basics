package arraylist;

import java.util.ArrayList;

public class ArrayListNumbers {

    public static void main(String[] args){

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println("All the values in Array List: "+list);
        System.out.println("First element in the list: "+list.get(0));
        System.out.println("Last element in the list: "+list.get(list.size()-1));
        System.out.println("Size of the list: "+list.size());



    }
}
