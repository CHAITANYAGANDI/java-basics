package arrays;

public class CountEvenOddInArray {

    public static void main(String[] args){

        int[] num = {12,13,14,15,16};

        int evenCount = 0;

        int oddCount = 0;

        for(int i=0;i<num.length;i++){

            if (num[i]%2==0){

                evenCount = evenCount+1;
            }

            else{
                oddCount = oddCount+1;
            }

        }

        System.out.println("Count of Even Numbers: "+evenCount);
        System.out.println("Count of Odd Numbers: "+oddCount);
    }
}
