package strings;

import java.util.Scanner;

public class CheckStringsEqual {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String first = sc.nextLine();

        System.out.println("Enter second string:");
        String second = sc.nextLine();

        if (first.equals(second)) {
            System.out.println("Both are equal");
        } else {
            System.out.println("Both are different");
        }
    }
}