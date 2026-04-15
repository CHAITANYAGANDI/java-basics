package arraylist;

import java.util.ArrayList;

public class RemoveFromArrayList {

    public static void main(String[] args){

        ArrayList<String> list = new ArrayList<>();

        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");

        System.out.println("list before deleting element: "+list);
        list.remove("a");
        System.out.println("list after deleting element: "+list);



    }
}
