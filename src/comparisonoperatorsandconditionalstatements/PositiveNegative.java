package comparisonoperatorsandconditionalstatements;

import java.util.Scanner;

public class PositiveNegative {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number: ");
        int n = sc.nextInt();

        if(n<0){
            System.out.println("given number is Negative");
        }
        else if(n>0){

            System.out.println("given number is Positive");
        }

        else{

            System.out.println("Given number is Zero");
        }
    }
}
