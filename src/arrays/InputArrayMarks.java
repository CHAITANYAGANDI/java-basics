package arrays;

import java.util.Scanner;

public class InputArrayMarks {

    public static void main(String[] args){

        int[] values = new int[5];

        Scanner sc =  new Scanner(System.in);

        System.out.println("Enter 5 Subject Marks");

        for(int i=0;i<values.length;i++){

            values[i] = sc.nextInt();

        }
        System.out.println("your 5 subject marks are below");

        for(int i=0;i<values.length;i++){

            System.out.println(values[i]);

        }
    }
}
