package comparisonoperatorsandconditionalstatements;

import java.util.Scanner;

public class PassFail {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number: ");
        int n = sc.nextInt();

        if (n >= 35) {
            System.out.println("Pass");
        }
        else if(n<0){
            System.out.println("Invalid marks");
        }
        else {

            System.out.println("Fail");
        }
    }
}