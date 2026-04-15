package arrays;

public class FindMaxInArray {

    public static void main (String[] args){

        int[] num = {12,13,14,15};

        int max = num[0];

        for(int i=0;i<num.length;i++){

            if(num[i]>max){

                max = num[i];
            }

        }

        System.out.println("Max value in a Array: "+max);
    }
}
