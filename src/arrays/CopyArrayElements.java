package arrays;

import java.util.Arrays;

public class CopyArrayElements {

    public static void main(String[] args){

        int[] num = {12,23,34,45,66};

        int[] copy = num.clone();

        System.out.println("Original Array Values: "+Arrays.toString(num));
        System.out.println("Copied Array Values: "+ Arrays.toString(copy));
    }
}
