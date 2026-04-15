package arrays;

import java.util.Scanner;

public class AverageOfArray {
    public static void main(String[] args){
        int[] values = new int[5];
        Scanner input = new Scanner(System.in);

        System.out.println("Enter 5 values to get the total and average");

        for(int i=0;i<values.length;i++){
            values[i] = input.nextInt();
        }

        int total = 0;

        for(int i=0;i<values.length;i++){
            total = total + values[i];
        }

        System.out.println("Total: " + total);
        System.out.println("Average: " + ((double) total / values.length));
    }
}