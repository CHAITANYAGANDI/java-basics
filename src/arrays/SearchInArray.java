package arrays;

public class SearchInArray {

    public static void main(String[] args){

        int[] num = {12,13,14,15,16};

        boolean found = false;

        int tar = 16;


        for(int i=0;i<num.length;i++){

            if (num[i] == tar){

                found = true;
                break;
            }
        }

        if (found){

            System.out.println("Found");

        }

        else{
            System.out.println("Not found");

        }


    }
}
