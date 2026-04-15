package strings;

import java.util.Scanner;

public class ContainsJava {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        if (sentence.toLowerCase().contains("java")) {
            System.out.println("Java found");
        } else {
            System.out.println("Java not found");
        }
    }
}