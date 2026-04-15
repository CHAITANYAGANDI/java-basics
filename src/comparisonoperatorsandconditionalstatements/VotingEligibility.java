package comparisonoperatorsandconditionalstatements;

import java.util.Scanner;

public class VotingEligibility {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number: ");
        int n = sc.nextInt();

        if(n>=18){
            System.out.println("Eligible to Vote");
        }

        else if(n<=0){

            System.out.println("Invalid Age");
        }

        else{

            System.out.println("Not Eligible to Vote");
        }
    }
}
