package arrays;

public class SumOfArray {

    public static void main(String[] args){

        int[] num = {12,13,14,15,16};

        int sum = 0;

        for(int i=0;i<num.length;i++){

            sum=sum+num[i];
        }

        System.out.println("Sum: "+sum);
    }
}
