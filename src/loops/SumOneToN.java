package loops;

import java.util.Scanner;

public class SumOneToN {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number to get Sum");
        int n = sc.nextInt();
        int sum = 0;


        for(int i=1;i<=n;i++){

            sum = sum+i;
        }

        System.out.println(sum);
    }
}
