package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class InputArrayList {

    public static void main(String[] args){

        ArrayList<String> list = new ArrayList<>();

        Scanner input = new Scanner(System.in);

        for(int i=0;i<5;i++){

            String name = input.nextLine();
            list.add(name);
        }

        System.out.println("Names present in the list: "+list);
    }
}
