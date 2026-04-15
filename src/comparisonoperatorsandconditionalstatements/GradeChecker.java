package comparisonoperatorsandconditionalstatements;

import java.util.Scanner;

public class GradeChecker {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Marks: ");
        int n = sc.nextInt();

        if(n>=90){
            System.out.println("A");
        }
        else if(n>=75){
            System.out.println("B");
        }
        else if(n>=50){
            System.out.println("C");
        }
        else if(n<0){
            System.out.println("Invalid Marks");
        }
        else{

            System.out.println("F");
        }
    }
}
