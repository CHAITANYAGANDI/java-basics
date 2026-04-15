package comparisonoperatorsandconditionalstatements;

import java.util.Scanner;

public class GreaterNumber {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Two Numbers to find which is greater one: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a>b){
            System.out.println("Greater number is "+a);
        }
        else if(b>a){

            System.out.println("Greater number is "+b);

        }

        else if(a==b){

            System.out.println("Both numbers are equal");
        }
    }
}
