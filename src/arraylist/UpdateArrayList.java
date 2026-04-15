package arraylist;

import java.util.ArrayList;

public class UpdateArrayList {

    public static void main(String[] args){

        ArrayList<String> list = new ArrayList<>();

        list.add("Toronto");
        list.add("Montreal");
        list.add("Vancouver");

        System.out.println("List before updating: "+list);
        list.set(1,"Quebec");
        System.out.println("List after updating: "+list);

    }
}
